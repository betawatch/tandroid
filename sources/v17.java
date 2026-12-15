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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class v17 extends fg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public t17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ x17 x;

    public v17(x17 x17Var) {
        this.x = x17Var;
        Context context = x17Var.E;
        this.d = LayoutInflater.from(context);
        this.e = j4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = j4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = j4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = j4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        this.x.M.values().remove(bh9Var);
    }

    public final void D(int i, View view) {
        v07 v07Var = new v07(i, view.getLayoutParams().height, view, (byte) 1);
        v07Var.setAnimationListener(new he(this, (byte) 2));
        v07Var.setDuration(this.s);
        v07Var.setInterpolator(this.w);
        view.startAnimation(v07Var);
    }

    public final Drawable E(j27 j27Var) {
        Uri uri = j27Var.f;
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
        int i = j27Var.n;
        return i != 1 ? i != 2 ? j27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        z17 z17Var;
        x17 x17Var = this.x;
        ArrayList arrayList = x17Var.y;
        arrayList.clear();
        ArrayList arrayList2 = x17Var.w;
        ArrayList arrayList3 = new ArrayList();
        i27 i27Var = x17Var.r.a;
        l27.b();
        for (j27 j27Var : DesugarCollections.unmodifiableList(i27Var.b)) {
            pd3 b = x17Var.r.b(j27Var);
            if (b != null && (z17Var = (z17) b.b) != null && z17Var.d) {
                arrayList3.add(j27Var);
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
        x17 x17Var = this.x;
        ArrayList arrayList2 = x17Var.x;
        Context context = x17Var.E;
        ArrayList arrayList3 = x17Var.w;
        this.r = new t17(x17Var.r, 1);
        ArrayList arrayList4 = x17Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new t17(x17Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new t17((j27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                j27 j27Var = (j27) obj2;
                if (!arrayList4.contains(j27Var)) {
                    if (!z2) {
                        x17Var.r.getClass();
                        a27 a = j27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new t17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new t17(j27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                j27 j27Var2 = (j27) obj3;
                j27 j27Var3 = x17Var.r;
                if (j27Var3 != j27Var2) {
                    if (!z) {
                        j27Var3.getClass();
                        a27 a2 = j27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new t17(k, 2));
                        z = true;
                    }
                    arrayList.add(new t17(j27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // fg9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // fg9
    public final int d(int i) {
        t17 t17Var;
        if (i == 0) {
            t17Var = this.r;
        } else {
            t17Var = (t17) this.c.get(i - 1);
        }
        return t17Var.b;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        pd3 b;
        z17 z17Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (t17) arrayList.get(i - 1)).b;
        boolean z = true;
        t17 t17Var = i == 0 ? this.r : (t17) arrayList.get(i - 1);
        x17 x17Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            x17Var.M.put(((j27) t17Var.a).c, (p17) bh9Var);
            r17 r17Var = (r17) bh9Var;
            View view = r17Var.a;
            x17 x17Var2 = r17Var.B.x;
            if (x17Var2.j0 && DesugarCollections.unmodifiableList(x17Var2.r.v).size() > 1) {
                i2 = r17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            j27 j27Var = (j27) t17Var.a;
            r17Var.t(j27Var);
            r17Var.z.setText(j27Var.d);
            return;
        }
        if (b2 == 2) {
            ((s17) bh9Var).v.setText(t17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                irb.a();
                return;
            }
            q17 q17Var = (q17) bh9Var;
            View view2 = q17Var.v;
            j27 j27Var2 = (j27) t17Var.a;
            q17Var.A = j27Var2;
            ImageView imageView = q17Var.w;
            imageView.setVisibility(0);
            q17Var.x.setVisibility(4);
            v17 v17Var = q17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(v17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == j27Var2) ? q17Var.z : 1.0f);
            view2.setOnClickListener(new h6(q17Var, (byte) 11));
            imageView.setImageDrawable(v17Var.E(j27Var2));
            q17Var.y.setText(j27Var2.d);
            return;
        }
        x17Var.M.put(((j27) t17Var.a).c, (p17) bh9Var);
        u17 u17Var = (u17) bh9Var;
        float f = u17Var.F;
        h6 h6Var = u17Var.H;
        ImageView imageView2 = u17Var.A;
        View view3 = u17Var.z;
        CheckBox checkBox = u17Var.E;
        j27 j27Var3 = (j27) t17Var.a;
        v17 v17Var2 = u17Var.I;
        x17 x17Var3 = v17Var2.x;
        if (j27Var3 == x17Var3.r && DesugarCollections.unmodifiableList(j27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(j27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                j27 j27Var4 = (j27) it.next();
                if (!x17Var3.w.contains(j27Var4)) {
                    j27Var3 = j27Var4;
                    break;
                }
            }
        }
        u17Var.t(j27Var3);
        imageView2.setImageDrawable(v17Var2.E(j27Var3));
        u17Var.C.setText(j27Var3.d);
        checkBox.setVisibility(0);
        boolean v = u17Var.v(j27Var3);
        boolean z2 = !x17Var3.y.contains(j27Var3) && (!u17Var.v(j27Var3) || DesugarCollections.unmodifiableList(x17Var3.r.v).size() >= 2) && (!u17Var.v(j27Var3) || ((b = x17Var3.r.b(j27Var3)) != null && ((z17Var = (z17) b.b) == null || z17Var.c)));
        checkBox.setChecked(v);
        u17Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        u17Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = u17Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = u17Var.D;
        if (v && !u17Var.v.e()) {
            i2 = u17Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new r17(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new s17(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new u17(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new q17(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        irb.a();
        return null;
    }
}
