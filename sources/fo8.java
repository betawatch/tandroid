// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fo8 extends sn8 {
    public final ArrayList K2;

    public fo8(e eVar, int i, ArrayList arrayList, ave aveVar) {
        super(eVar, i, null, null, null, aveVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new cl8(this, (byte) 4));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, f2i.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        a89 a89Var = this.m1;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, pm.M(64.0f));
        Context context = getContext();
        int i3 = n14.h;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, f2i.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            n14 n14Var = new n14(context, 47.0f);
            n14Var.b = false;
            w8d w8dVar = (w8d) arrayList2.get(0);
            md0 md0Var = (md0) n14Var.f;
            md0Var.p(w8dVar);
            ((vf0) n14Var.c).h(w8dVar, md0Var);
            frameLayout2.addView(n14Var, 0, f2i.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, f2i.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                w8d w8dVar2 = (w8d) arrayList2.get(i5);
                n14 n14Var2 = new n14(context, 41.5f);
                eo8 eo8Var = (eo8) n14Var2.d;
                md0 md0Var2 = (md0) n14Var2.f;
                md0Var2.p(w8dVar2);
                ((vf0) n14Var2.c).h(w8dVar2, md0Var2);
                frameLayout2.addView(n14Var2, 0, f2i.e(83, 83, 17));
                n14Var2.setTranslationX(pm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    eo8Var.setAlpha(1.0f);
                    eo8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * pm.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        fo8 fo8Var = new fo8(R, yhf.w0, arrayList, R.getResourceProvider());
        fo8Var.D2 = true;
        fo8Var.E2 = true;
        fo8Var.show();
    }

    @Override // sn8
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new jk((byte) 10));
            view.setClipToOutline(true);
            fwe.h(eve.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -pm.M(6.0f);
        }
    }

    @Override // sn8
    public final void V0(rve rveVar) {
        View view = this.v2;
        ArrayList arrayList = this.K2;
        rveVar.addView(view, f2i.k(0.0f, arrayList.size() == 1 ? 28.0f : 34.0f, 0.0f, arrayList.size() == 1 ? 9.0f : 14.0f, -1, arrayList.size() == 1 ? 94 : 83));
    }

    @Override // sn8
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(pm.M(30.0f), 0, pm.M(30.0f), 0);
        this.J2.setLineSpacing(pm.M(2.0f), 1.0f);
        x76 x76Var = this.I2[0];
        ArrayList arrayList = this.K2;
        x76Var.setText(md6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = pm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = pm.M(4.0f);
        int size = arrayList.size();
        if (size == 1) {
            a0 = md6.a0(null, null, 2131749342, md6.a0(null, null, 2131749344, hif.k((w8d) arrayList.get(0), true)));
        } else if (size == 2) {
            a0 = md6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, md6.a0("GiftPremiumUsersTwo", null, 2131749337, hif.k((w8d) arrayList.get(0), true), hif.k((w8d) arrayList.get(1), true)));
        } else if (size != 3) {
            a0 = md6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", md6.a0("GiftPremiumUsersThree", null, 2131749338, hif.k((w8d) arrayList.get(0), true), hif.k((w8d) arrayList.get(1), true), hif.k((w8d) arrayList.get(2), true)));
        } else {
            a0 = md6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, md6.a0("GiftPremiumUsersThree", null, 2131749338, hif.k((w8d) arrayList.get(0), true), hif.k((w8d) arrayList.get(1), true), hif.k((w8d) arrayList.get(2), true)));
        }
        this.J2.setText(pm.X2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        x76 x76Var2 = this.J2;
        if (size2 == 1) {
            x76Var2.append(pm.X2(md6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749357, hif.k((w8d) arrayList.get(0), true))));
        } else {
            x76Var2.append(pm.X2(md6.M0(2131749358, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override // sn8
    public final void b1() {
        this.Z1 = 1;
        this.a2 = 0;
        this.d2 = 1;
        int size = this.R1.size();
        int i = 1 + size;
        this.e2 = i;
        this.Z1 = size + 2;
        this.h2 = i;
    }
}
