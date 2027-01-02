// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lgf extends e {
    public za a;
    public mt0 b;
    public int c;
    public int d;

    public lgf() {
        super(null);
        this.c = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        d0f d0fVar = new d0f(this, (byte) 6);
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setBackButtonDrawable(new ye0(false));
            this.simpleActionBar.setTitle(g0());
            this.simpleActionBar.setActionBarMenuOnItemClick(d0fVar);
        } else {
            this.actionBar.setBackButtonDrawable(new ye0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(g0());
            this.actionBar.setActionBarMenuOnItemClick(d0fVar);
        }
        this.b = new mt0(context, null, (byte) 4);
        if (!useSimpleActionBar()) {
            fwe.h(eve.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (qjf) new kxa(this, (byte) 11), (vjf) new kgf(this), (wjf) new kgf(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, f2i.c(-1.0f, -1));
        mt0 mt0Var = this.b;
        this.fragmentView = mt0Var;
        return mt0Var;
    }

    public void e0(ArrayList arrayList, jgf jgfVar) {
        arrayList.add(zef.v("Contacts and chats"));
        arrayList.add(zef.e(1, md6.M0(2131751552, null)));
        arrayList.add(zef.e(2, md6.M0(2131751546, null)));
        arrayList.add(zef.e(3, md6.M0(2131751545, null)));
        arrayList.add(zef.e(4, md6.M0(2131751544, null)));
        arrayList.add(zef.e(5, md6.M0(2131751547, null)));
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("Data"));
        arrayList.add(zef.e(8, md6.M0(2131751566, null)));
        arrayList.add(zef.e(45, "Forget all hints"));
        arrayList.add(zef.e(35, "Reload app config"));
        boolean z = i21.a;
        arrayList.add(zef.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("App"));
        a.t();
        a.m();
        arrayList.add(zef.e(10, md6.M0(2131751567, null)));
        arrayList.add(zef.e(37, "Make Memory Dump"));
        arrayList.add(zef.E(null));
        arrayList.add(zef.v(md6.M0(2131745006, null)));
        arrayList.add(zef.e(51, md6.M0(2131745513, null)));
        arrayList.add(zef.e(52, md6.M0(2131753872, null)));
        arrayList.add(zef.e(53, md6.M0(2131748972, null)));
        arrayList.add(zef.e(54, "Offline map"));
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("Interface"));
        pm.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            zef i = zef.i(34, md6.M0(2131751543, null));
            i.N(yda.R0);
            arrayList.add(i);
        }
        zef i2 = zef.i(36, "Force Forum Tabs");
        i2.N(yda.m);
        arrayList.add(i2);
        zef i3 = zef.i(39, "Frame metrics");
        i3.N(yda.n);
        arrayList.add(i3);
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("Camera and media"));
        zef i4 = zef.i(7, md6.M0(2131751555, null));
        i4.N(yda.t0);
        arrayList.add(i4);
        zef i5 = zef.i(23, md6.M0(2131751557, null));
        i5.N(qs3.g0(getParentActivity()));
        arrayList.add(i5);
        zef i6 = zef.i(24, "SurfaceView in stories");
        i6.N(yda.W);
        arrayList.add(i6);
        zef i7 = zef.i(33, "Video qualities debug");
        i7.N(yda.N0);
        arrayList.add(i7);
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("Calls"));
        arrayList.add(zef.e(9, md6.M0(2131751568, null)));
        arrayList.add(zef.E(null));
        arrayList.add(zef.v("WebView"));
        arrayList.add(zef.e(15, md6.M0(2131751564, null)));
        zef i8 = zef.i(16, md6.M0(2131751553, null));
        i8.N(yda.F0);
        arrayList.add(i8);
        zef i9 = zef.i(32, "Adaptive browser colors");
        i9.N(yda.q0);
        arrayList.add(i9);
        zef i10 = zef.i(26, "Invoice Payment");
        i10.N(yda.Y);
        arrayList.add(i10);
        arrayList.add(zef.E(null));
    }

    public CharSequence g0() {
        return md6.M0(2131742186, null);
    }

    public boolean i0(zef zefVar, View view) {
        return false;
    }

    public void h0(zef zefVar, View view) {
    }
}
