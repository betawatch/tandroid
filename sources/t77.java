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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t77 extends gn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public r77 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ v77 x;

    public t77(v77 v77Var) {
        this.x = v77Var;
        Context context = v77Var.H;
        this.d = LayoutInflater.from(context);
        this.e = nff.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = nff.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = nff.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = nff.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        this.x.P.values().remove(co9Var);
    }

    public final void D(int i, View view) {
        t67 t67Var = new t67(i, view.getLayoutParams().height, view, (byte) 1);
        t67Var.setAnimationListener(new ie(this, (byte) 2));
        t67Var.setDuration(this.s);
        t67Var.setInterpolator(this.w);
        view.startAnimation(t67Var);
    }

    public final Drawable E(h87 h87Var) {
        Uri uri = h87Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = h87Var.n;
        return i != 1 ? i != 2 ? h87Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        x77 x77Var;
        v77 v77Var = this.x;
        ArrayList arrayList = v77Var.y;
        arrayList.clear();
        ArrayList arrayList2 = v77Var.w;
        ArrayList arrayList3 = new ArrayList();
        g87 g87Var = v77Var.r.a;
        j87.b();
        for (h87 h87Var : DesugarCollections.unmodifiableList(g87Var.b)) {
            ah3 b = v77Var.r.b(h87Var);
            if (b != null && (x77Var = (x77) b.a) != null && x77Var.d) {
                arrayList3.add(h87Var);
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
        v77 v77Var = this.x;
        ArrayList arrayList2 = v77Var.x;
        Context context = v77Var.H;
        ArrayList arrayList3 = v77Var.w;
        this.r = new r77(v77Var.r, 1);
        ArrayList arrayList4 = v77Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new r77(v77Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new r77((h87) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                h87 h87Var = (h87) obj2;
                if (!arrayList4.contains(h87Var)) {
                    if (!z2) {
                        v77Var.r.getClass();
                        y77 a = h87.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new r77(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new r77(h87Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                h87 h87Var2 = (h87) obj3;
                h87 h87Var3 = v77Var.r;
                if (h87Var3 != h87Var2) {
                    if (!z) {
                        h87Var3.getClass();
                        y77 a2 = h87.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new r77(k, 2));
                        z = true;
                    }
                    arrayList.add(new r77(h87Var2, 4));
                }
            }
        }
        F();
    }

    @Override // gn9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // gn9
    public final int d(int i) {
        r77 r77Var;
        if (i == 0) {
            r77Var = this.r;
        } else {
            r77Var = (r77) this.c.get(i - 1);
        }
        return r77Var.b;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ah3 b;
        x77 x77Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (r77) arrayList.get(i - 1)).b;
        boolean z = true;
        r77 r77Var = i == 0 ? this.r : (r77) arrayList.get(i - 1);
        v77 v77Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            v77Var.P.put(((h87) r77Var.a).c, (n77) co9Var);
            p77 p77Var = (p77) co9Var;
            View view = p77Var.a;
            v77 v77Var2 = p77Var.B.x;
            if (v77Var2.m0 && DesugarCollections.unmodifiableList(v77Var2.r.v).size() > 1) {
                i2 = p77Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            h87 h87Var = (h87) r77Var.a;
            p77Var.t(h87Var);
            p77Var.z.setText(h87Var.d);
            return;
        }
        if (b2 == 2) {
            ((q77) co9Var).v.setText(r77Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                wzb.a();
                return;
            }
            o77 o77Var = (o77) co9Var;
            View view2 = o77Var.v;
            h87 h87Var2 = (h87) r77Var.a;
            o77Var.A = h87Var2;
            ImageView imageView = o77Var.w;
            imageView.setVisibility(0);
            o77Var.x.setVisibility(4);
            t77 t77Var = o77Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(t77Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == h87Var2) ? o77Var.z : 1.0f);
            view2.setOnClickListener(new h6(o77Var, (byte) 11));
            imageView.setImageDrawable(t77Var.E(h87Var2));
            o77Var.y.setText(h87Var2.d);
            return;
        }
        v77Var.P.put(((h87) r77Var.a).c, (n77) co9Var);
        s77 s77Var = (s77) co9Var;
        float f = s77Var.F;
        h6 h6Var = s77Var.H;
        ImageView imageView2 = s77Var.A;
        View view3 = s77Var.z;
        CheckBox checkBox = s77Var.E;
        h87 h87Var3 = (h87) r77Var.a;
        t77 t77Var2 = s77Var.I;
        v77 v77Var3 = t77Var2.x;
        if (h87Var3 == v77Var3.r && DesugarCollections.unmodifiableList(h87Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(h87Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h87 h87Var4 = (h87) it.next();
                if (!v77Var3.w.contains(h87Var4)) {
                    h87Var3 = h87Var4;
                    break;
                }
            }
        }
        s77Var.t(h87Var3);
        imageView2.setImageDrawable(t77Var2.E(h87Var3));
        s77Var.C.setText(h87Var3.d);
        checkBox.setVisibility(0);
        boolean v = s77Var.v(h87Var3);
        boolean z2 = !v77Var3.y.contains(h87Var3) && (!s77Var.v(h87Var3) || DesugarCollections.unmodifiableList(v77Var3.r.v).size() >= 2) && (!s77Var.v(h87Var3) || ((b = v77Var3.r.b(h87Var3)) != null && ((x77Var = (x77) b.a) == null || x77Var.c)));
        checkBox.setChecked(v);
        s77Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        s77Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = s77Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = s77Var.D;
        if (v && !s77Var.v.e()) {
            i2 = s77Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new p77(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new q77(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new s77(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new o77(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        wzb.a();
        return null;
    }
}
