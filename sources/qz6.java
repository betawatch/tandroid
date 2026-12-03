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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qz6 extends rc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public oz6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ sz6 x;

    public qz6(sz6 sz6Var) {
        this.x = sz6Var;
        Context context = sz6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = i0f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = i0f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = i0f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = i0f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        this.x.M.values().remove(od9Var);
    }

    public final void D(int i, View view) {
        qy6 qy6Var = new qy6(i, view.getLayoutParams().height, view, (byte) 1);
        qy6Var.setAnimationListener(new td(this, (byte) 2));
        qy6Var.setDuration(this.s);
        qy6Var.setInterpolator(this.w);
        view.startAnimation(qy6Var);
    }

    public final Drawable E(f07 f07Var) {
        Uri uri = f07Var.f;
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
        int i = f07Var.n;
        return i != 1 ? i != 2 ? f07Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        uz6 uz6Var;
        sz6 sz6Var = this.x;
        ArrayList arrayList = sz6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = sz6Var.w;
        ArrayList arrayList3 = new ArrayList();
        e07 e07Var = sz6Var.r.a;
        h07.b();
        for (f07 f07Var : DesugarCollections.unmodifiableList(e07Var.b)) {
            nz3 b = sz6Var.r.b(f07Var);
            if (b != null && (uz6Var = (uz6) b.b) != null && uz6Var.d) {
                arrayList3.add(f07Var);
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
        sz6 sz6Var = this.x;
        ArrayList arrayList2 = sz6Var.x;
        Context context = sz6Var.E;
        ArrayList arrayList3 = sz6Var.w;
        this.r = new oz6(sz6Var.r, 1);
        ArrayList arrayList4 = sz6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new oz6(sz6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new oz6((f07) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                f07 f07Var = (f07) obj2;
                if (!arrayList4.contains(f07Var)) {
                    if (!z2) {
                        sz6Var.r.getClass();
                        vz6 a = f07.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new oz6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new oz6(f07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                f07 f07Var2 = (f07) obj3;
                f07 f07Var3 = sz6Var.r;
                if (f07Var3 != f07Var2) {
                    if (!z) {
                        f07Var3.getClass();
                        vz6 a2 = f07.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new oz6(k, 2));
                        z = true;
                    }
                    arrayList.add(new oz6(f07Var2, 4));
                }
            }
        }
        F();
    }

    @Override // rc9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // rc9
    public final int d(int i) {
        oz6 oz6Var;
        if (i == 0) {
            oz6Var = this.r;
        } else {
            oz6Var = (oz6) this.c.get(i - 1);
        }
        return oz6Var.b;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        nz3 b;
        uz6 uz6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (oz6) arrayList.get(i - 1)).b;
        boolean z = true;
        oz6 oz6Var = i == 0 ? this.r : (oz6) arrayList.get(i - 1);
        sz6 sz6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            sz6Var.M.put(((f07) oz6Var.a).c, (kz6) od9Var);
            mz6 mz6Var = (mz6) od9Var;
            View view = mz6Var.a;
            sz6 sz6Var2 = mz6Var.B.x;
            if (sz6Var2.j0 && DesugarCollections.unmodifiableList(sz6Var2.r.v).size() > 1) {
                i2 = mz6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            f07 f07Var = (f07) oz6Var.a;
            mz6Var.t(f07Var);
            mz6Var.z.setText(f07Var.d);
            return;
        }
        if (b2 == 2) {
            ((nz6) od9Var).v.setText(oz6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                jnb.c();
                return;
            }
            lz6 lz6Var = (lz6) od9Var;
            View view2 = lz6Var.v;
            f07 f07Var2 = (f07) oz6Var.a;
            lz6Var.A = f07Var2;
            ImageView imageView = lz6Var.w;
            imageView.setVisibility(0);
            lz6Var.x.setVisibility(4);
            qz6 qz6Var = lz6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(qz6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == f07Var2) ? lz6Var.z : 1.0f);
            view2.setOnClickListener(new g6(lz6Var, (byte) 11));
            imageView.setImageDrawable(qz6Var.E(f07Var2));
            lz6Var.y.setText(f07Var2.d);
            return;
        }
        sz6Var.M.put(((f07) oz6Var.a).c, (kz6) od9Var);
        pz6 pz6Var = (pz6) od9Var;
        float f = pz6Var.F;
        g6 g6Var = pz6Var.H;
        ImageView imageView2 = pz6Var.A;
        View view3 = pz6Var.z;
        CheckBox checkBox = pz6Var.E;
        f07 f07Var3 = (f07) oz6Var.a;
        qz6 qz6Var2 = pz6Var.I;
        sz6 sz6Var3 = qz6Var2.x;
        if (f07Var3 == sz6Var3.r && DesugarCollections.unmodifiableList(f07Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(f07Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f07 f07Var4 = (f07) it.next();
                if (!sz6Var3.w.contains(f07Var4)) {
                    f07Var3 = f07Var4;
                    break;
                }
            }
        }
        pz6Var.t(f07Var3);
        imageView2.setImageDrawable(qz6Var2.E(f07Var3));
        pz6Var.C.setText(f07Var3.d);
        checkBox.setVisibility(0);
        boolean v = pz6Var.v(f07Var3);
        boolean z2 = !sz6Var3.y.contains(f07Var3) && (!pz6Var.v(f07Var3) || DesugarCollections.unmodifiableList(sz6Var3.r.v).size() >= 2) && (!pz6Var.v(f07Var3) || ((b = sz6Var3.r.b(f07Var3)) != null && ((uz6Var = (uz6) b.b) == null || uz6Var.c)));
        checkBox.setChecked(v);
        pz6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        pz6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = pz6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = pz6Var.D;
        if (v && !pz6Var.v.e()) {
            i2 = pz6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new mz6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new nz6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new pz6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new lz6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        jnb.c();
        return null;
    }
}
