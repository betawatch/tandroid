// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n17 extends mf9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public l17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ p17 x;

    public n17(p17 p17Var) {
        this.x = p17Var;
        Context context = p17Var.E;
        this.d = LayoutInflater.from(context);
        this.e = y2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = y2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = y2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = y2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        this.x.M.values().remove(ig9Var);
    }

    public final void D(int i, View view) {
        n07 n07Var = new n07(i, view.getLayoutParams().height, view, (byte) 1);
        n07Var.setAnimationListener(new he(this, (byte) 2));
        n07Var.setDuration(this.s);
        n07Var.setInterpolator(this.w);
        view.startAnimation(n07Var);
    }

    public final Drawable E(b27 b27Var) {
        Uri uri = b27Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = b27Var.n;
        return i != 1 ? i != 2 ? b27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        r17 r17Var;
        p17 p17Var = this.x;
        ArrayList arrayList = p17Var.y;
        arrayList.clear();
        ArrayList arrayList2 = p17Var.w;
        ArrayList arrayList3 = new ArrayList();
        a27 a27Var = p17Var.r.a;
        d27.b();
        for (b27 b27Var : DesugarCollections.unmodifiableList(a27Var.b)) {
            tm4 b = p17Var.r.b(b27Var);
            if (b != null && (r17Var = (r17) b.b) != null && r17Var.d) {
                arrayList3.add(b27Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        p17 p17Var = this.x;
        ArrayList arrayList2 = p17Var.x;
        Context context = p17Var.E;
        ArrayList arrayList3 = p17Var.w;
        this.r = new l17(p17Var.r, 1);
        ArrayList arrayList4 = p17Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new l17(p17Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new l17((b27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                b27 b27Var = (b27) obj2;
                if (!arrayList4.contains(b27Var)) {
                    if (!z2) {
                        p17Var.r.getClass();
                        s17 a = b27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new l17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new l17(b27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                b27 b27Var2 = (b27) obj3;
                b27 b27Var3 = p17Var.r;
                if (b27Var3 != b27Var2) {
                    if (!z) {
                        b27Var3.getClass();
                        s17 a2 = b27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new l17(k, 2));
                        z = true;
                    }
                    arrayList.add(new l17(b27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // mf9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // mf9
    public final int d(int i) {
        l17 l17Var;
        if (i == 0) {
            l17Var = this.r;
        } else {
            l17Var = (l17) this.c.get(i - 1);
        }
        return l17Var.b;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        tm4 b;
        r17 r17Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (l17) arrayList.get(i - 1)).b;
        boolean z = true;
        l17 l17Var = i == 0 ? this.r : (l17) arrayList.get(i - 1);
        p17 p17Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            p17Var.M.put(((b27) l17Var.a).c, (h17) ig9Var);
            j17 j17Var = (j17) ig9Var;
            View view = j17Var.a;
            p17 p17Var2 = j17Var.B.x;
            if (p17Var2.j0 && DesugarCollections.unmodifiableList(p17Var2.r.v).size() > 1) {
                i2 = j17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            b27 b27Var = (b27) l17Var.a;
            j17Var.t(b27Var);
            j17Var.z.setText(b27Var.d);
            return;
        }
        if (b2 == 2) {
            ((k17) ig9Var).v.setText(l17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                bqb.b();
                return;
            }
            i17 i17Var = (i17) ig9Var;
            View view2 = i17Var.v;
            b27 b27Var2 = (b27) l17Var.a;
            i17Var.A = b27Var2;
            ImageView imageView = i17Var.w;
            imageView.setVisibility(0);
            i17Var.x.setVisibility(4);
            n17 n17Var = i17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(n17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == b27Var2) ? i17Var.z : 1.0f);
            view2.setOnClickListener(new h6(i17Var, (byte) 11));
            imageView.setImageDrawable(n17Var.E(b27Var2));
            i17Var.y.setText(b27Var2.d);
            return;
        }
        p17Var.M.put(((b27) l17Var.a).c, (h17) ig9Var);
        m17 m17Var = (m17) ig9Var;
        float f = m17Var.F;
        h6 h6Var = m17Var.H;
        ImageView imageView2 = m17Var.A;
        View view3 = m17Var.z;
        CheckBox checkBox = m17Var.E;
        b27 b27Var3 = (b27) l17Var.a;
        n17 n17Var2 = m17Var.I;
        p17 p17Var3 = n17Var2.x;
        if (b27Var3 == p17Var3.r && DesugarCollections.unmodifiableList(b27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(b27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b27 b27Var4 = (b27) it.next();
                if (!p17Var3.w.contains(b27Var4)) {
                    b27Var3 = b27Var4;
                    break;
                }
            }
        }
        m17Var.t(b27Var3);
        imageView2.setImageDrawable(n17Var2.E(b27Var3));
        m17Var.C.setText(b27Var3.d);
        checkBox.setVisibility(0);
        boolean v = m17Var.v(b27Var3);
        boolean z2 = !p17Var3.y.contains(b27Var3) && (!m17Var.v(b27Var3) || DesugarCollections.unmodifiableList(p17Var3.r.v).size() >= 2) && (!m17Var.v(b27Var3) || ((b = p17Var3.r.b(b27Var3)) != null && ((r17Var = (r17) b.b) == null || r17Var.c)));
        checkBox.setChecked(v);
        m17Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        m17Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = m17Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = m17Var.D;
        if (v && !m17Var.v.e()) {
            i2 = m17Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new j17(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new k17(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new m17(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new i17(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        bqb.b();
        return null;
    }
}
