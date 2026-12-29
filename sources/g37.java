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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g37 extends gh9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public e37 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ i37 x;

    public g37(i37 i37Var) {
        this.x = i37Var;
        Context context = i37Var.H;
        this.d = LayoutInflater.from(context);
        this.e = vvh.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = vvh.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = vvh.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = vvh.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        this.x.P.values().remove(ci9Var);
    }

    public final void D(int i, View view) {
        g27 g27Var = new g27(i, view.getLayoutParams().height, view, (byte) 1);
        g27Var.setAnimationListener(new df(this, (byte) 2));
        g27Var.setDuration(this.s);
        g27Var.setInterpolator(this.w);
        view.startAnimation(g27Var);
    }

    public final Drawable E(v37 v37Var) {
        Uri uri = v37Var.f;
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
        int i = v37Var.n;
        return i != 1 ? i != 2 ? v37Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        k37 k37Var;
        i37 i37Var = this.x;
        ArrayList arrayList = i37Var.y;
        arrayList.clear();
        ArrayList arrayList2 = i37Var.w;
        ArrayList arrayList3 = new ArrayList();
        u37 u37Var = i37Var.r.a;
        x37.b();
        for (v37 v37Var : DesugarCollections.unmodifiableList(u37Var.b)) {
            nk4 b = i37Var.r.b(v37Var);
            if (b != null && (k37Var = (k37) b.a) != null && k37Var.d) {
                arrayList3.add(v37Var);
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
        i37 i37Var = this.x;
        ArrayList arrayList2 = i37Var.x;
        Context context = i37Var.H;
        ArrayList arrayList3 = i37Var.w;
        this.r = new e37(i37Var.r, 1);
        ArrayList arrayList4 = i37Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new e37(i37Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new e37((v37) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                v37 v37Var = (v37) obj2;
                if (!arrayList4.contains(v37Var)) {
                    if (!z2) {
                        i37Var.r.getClass();
                        l37 a = v37.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new e37(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new e37(v37Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                v37 v37Var2 = (v37) obj3;
                v37 v37Var3 = i37Var.r;
                if (v37Var3 != v37Var2) {
                    if (!z) {
                        v37Var3.getClass();
                        l37 a2 = v37.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new e37(k, 2));
                        z = true;
                    }
                    arrayList.add(new e37(v37Var2, 4));
                }
            }
        }
        F();
    }

    @Override // gh9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        e37 e37Var;
        if (i == 0) {
            e37Var = this.r;
        } else {
            e37Var = (e37) this.c.get(i - 1);
        }
        return e37Var.b;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        nk4 b;
        k37 k37Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (e37) arrayList.get(i - 1)).b;
        boolean z = true;
        e37 e37Var = i == 0 ? this.r : (e37) arrayList.get(i - 1);
        i37 i37Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            i37Var.P.put(((v37) e37Var.a).c, (a37) ci9Var);
            c37 c37Var = (c37) ci9Var;
            View view = c37Var.a;
            i37 i37Var2 = c37Var.B.x;
            if (i37Var2.m0 && DesugarCollections.unmodifiableList(i37Var2.r.v).size() > 1) {
                i2 = c37Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            v37 v37Var = (v37) e37Var.a;
            c37Var.t(v37Var);
            c37Var.z.setText(v37Var.d);
            return;
        }
        if (b2 == 2) {
            ((d37) ci9Var).v.setText(e37Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                rfe.a();
                return;
            }
            b37 b37Var = (b37) ci9Var;
            View view2 = b37Var.v;
            v37 v37Var2 = (v37) e37Var.a;
            b37Var.A = v37Var2;
            ImageView imageView = b37Var.w;
            imageView.setVisibility(0);
            b37Var.x.setVisibility(4);
            g37 g37Var = b37Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(g37Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == v37Var2) ? b37Var.z : 1.0f);
            view2.setOnClickListener(new g6(b37Var, (byte) 12));
            imageView.setImageDrawable(g37Var.E(v37Var2));
            b37Var.y.setText(v37Var2.d);
            return;
        }
        i37Var.P.put(((v37) e37Var.a).c, (a37) ci9Var);
        f37 f37Var = (f37) ci9Var;
        float f = f37Var.F;
        g6 g6Var = f37Var.H;
        ImageView imageView2 = f37Var.A;
        View view3 = f37Var.z;
        CheckBox checkBox = f37Var.E;
        v37 v37Var3 = (v37) e37Var.a;
        g37 g37Var2 = f37Var.I;
        i37 i37Var3 = g37Var2.x;
        if (v37Var3 == i37Var3.r && DesugarCollections.unmodifiableList(v37Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(v37Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                v37 v37Var4 = (v37) it.next();
                if (!i37Var3.w.contains(v37Var4)) {
                    v37Var3 = v37Var4;
                    break;
                }
            }
        }
        f37Var.t(v37Var3);
        imageView2.setImageDrawable(g37Var2.E(v37Var3));
        f37Var.C.setText(v37Var3.d);
        checkBox.setVisibility(0);
        boolean v = f37Var.v(v37Var3);
        boolean z2 = !i37Var3.y.contains(v37Var3) && (!f37Var.v(v37Var3) || DesugarCollections.unmodifiableList(i37Var3.r.v).size() >= 2) && (!f37Var.v(v37Var3) || ((b = i37Var3.r.b(v37Var3)) != null && ((k37Var = (k37) b.a) == null || k37Var.c)));
        checkBox.setChecked(v);
        f37Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        f37Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = f37Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = f37Var.D;
        if (v && !f37Var.v.e()) {
            i2 = f37Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new c37(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new d37(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new f37(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new b37(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        rfe.a();
        return null;
    }
}
