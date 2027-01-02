// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class c7a extends o8 {
    public ArrayList A;
    public boolean B;
    public ks5 C;
    public iy9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public y6a p;
    public TextView q;
    public boolean r;
    public ylc s;
    public ohd t;
    public ks5 u;
    public View v;
    public a89 w;
    public h66 x;
    public Boolean y;
    public boolean z;

    @Override // o8, android.widget.PopupWindow
    public void dismiss() {
        if (this.B) {
            return;
        }
        ks5 ks5Var = this.C;
        if (ks5Var != null && ks5Var.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new t38((Object) this, this.C.getContext().getSystemService("window"), (byte) 19));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, ku1 ku1Var, eg egVar, View view, int i) {
        w8d b2;
        luc lucVar = (luc) list.get(i);
        if (this.z) {
            return;
        }
        if (lucVar.premium_required && !yhf.h(yhf.w0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.C == null) {
                this.C = new ks5((byte) 26, context, this);
            }
            iy9 iy9Var = this.D;
            if (iy9Var != null) {
                pm.r(iy9Var);
            }
            if (this.C.getParent() == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.format = -3;
                layoutParams.type = 99;
                layoutParams.flags |= TLObject.FLAG_31;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                pm.x3(windowManager, this.C, layoutParams);
                windowManager.addView(this.C, layoutParams);
            }
            if (ku1Var != null) {
                ks5 ks5Var = this.C;
                iu1 iu1Var = ku1Var.Na;
                iy9 iy9Var2 = new iy9((Object) this, (Object) ku1Var, (byte) 9);
                u1a u1aVar = new u1a(context, iu1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                vf0 vf0Var = u1aVar.a;
                vf0Var.setImageDrawable(drawable);
                int themedColor = u1aVar.getThemedColor(eve.qj);
                u1aVar.c = themedColor;
                vf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                u1aVar.b.setText(pm.X2(md6.M0(2131745178, null)));
                u31 u31Var = new u31(iu1Var, context, true);
                u31Var.e(md6.M0(2131745177, null));
                u31Var.b = iy9Var2;
                u1aVar.setButton(u31Var);
                w31 f = w31.f(ks5Var, u1aVar, 1500);
                f.e.addCallback(new a7a(this, f));
                f.j();
            }
            iy9 iy9Var3 = new iy9((Object) this, (Object) windowManager, (byte) 10);
            this.D = iy9Var3;
            pm.i3(iy9Var3, 2500L);
            return;
        }
        this.z = true;
        a89 a89Var = this.w;
        b7a b7aVar = (b7a) view;
        ylc ylcVar = lucVar.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) egVar.b;
        nlb nlbVar = (nlb) egVar.c;
        rd7 rd7Var = (rd7) egVar.d;
        float f2 = ChatActivityEnterView.s9;
        if (chatActivityEnterView.u0 == null) {
            return;
        }
        if (nlbVar != null) {
            nlbVar.default_send_as = ylcVar;
        }
        chatActivityEnterView.Q2(true);
        iy1 iy1Var = chatActivityEnterView.R3;
        if (iy1Var == null || !iy1Var.A0(pth.n(ylcVar))) {
            long j = chatActivityEnterView.I3;
            long n = pth.n(ylcVar);
            nlb P0 = rd7Var.P0(-j);
            if (P0 != null) {
                P0.default_send_as = rd7Var.C1(n);
                rd7Var.getMessagesStorage().U1(P0, false);
                rd7Var.getNotificationCenter().k(jq7.F, Long.valueOf(j), P0.default_send_as);
            }
            nee neeVar = new nee();
            neeVar.peer = rd7Var.n1(j);
            neeVar.send_as = rd7Var.n1(n);
            rd7Var.getConnectionsManager().sendRequest(neeVar, new z77(rd7Var, j, (byte) 13), 64);
        }
        int[] iArr = new int[2];
        dka dkaVar = b7aVar.a;
        boolean isSelected = dkaVar.isSelected();
        dkaVar.getLocationInWindow(iArr);
        dkaVar.a(true, true);
        dka dkaVar2 = new dka(chatActivityEnterView.getContext());
        long j2 = ylcVar.channel_id;
        if (j2 != 0) {
            jlb O0 = rd7Var.O0(Long.valueOf(j2));
            if (O0 != null) {
                dkaVar2.setAvatar(O0);
            }
        } else {
            long j3 = ylcVar.user_id;
            if (j3 != 0 && (b2 = rd7Var.b2(Long.valueOf(j3))) != null) {
                dkaVar2.setAvatar(b2);
            }
        }
        for (int i2 = 0; i2 < a89Var.getChildCount(); i2++) {
            View childAt = a89Var.getChildAt(i2);
            if ((childAt instanceof b7a) && childAt != b7aVar) {
                ((b7a) childAt).a.a(false, true);
            }
        }
        pm.i3(new po1(chatActivityEnterView, dkaVar2, iArr, b7aVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(eoa... eoaVarArr) {
        y6a y6aVar = this.p;
        ks5 ks5Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((eoa) obj).d();
        }
        arrayList.clear();
        ks5Var.setPivotX(pm.M(8.0f));
        ks5Var.setPivotY(ks5Var.getMeasuredHeight() - pm.M(8.0f));
        y6aVar.setPivotX(0.0f);
        y6aVar.setPivotY(0.0f);
        ks5Var.setScaleX(1.0f);
        ks5Var.setScaleY(1.0f);
        y6aVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        eoa eoaVar = new eoa(ks5Var, eoa.q);
        eoaVar.m = op1.k(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        eoaVar.b(new gt3(this) { // from class: v6a
            public final /* synthetic */ c7a b;

            {
                this.b = this;
            }

            @Override // gt3
            public final void a(eoa eoaVar2, float f, float f2) {
                byte b = objArr2;
                c7a c7aVar = this.b;
                switch (b) {
                    case 0:
                        c7aVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        c7aVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        eoa eoaVar2 = new eoa(ks5Var, eoa.r);
        eoaVar2.m = op1.k(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        eoaVar2.b(new gt3(this) { // from class: v6a
            public final /* synthetic */ c7a b;

            {
                this.b = this;
            }

            @Override // gt3
            public final void a(eoa eoaVar22, float f, float f2) {
                byte b = c;
                c7a c7aVar = this.b;
                switch (b) {
                    case 0:
                        c7aVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        c7aVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        et3 et3Var = eoa.v;
        eoa eoaVar3 = new eoa(ks5Var, et3Var);
        eoaVar3.m = op1.k(0.0f, 750.0f, 1.0f);
        eoa eoaVar4 = new eoa(y6aVar, et3Var);
        eoaVar4.m = op1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(eoaVar, eoaVar2, eoaVar3, eoaVar4));
        for (eoa eoaVar5 : eoaVarArr) {
            if (eoaVar5 != null) {
                arrayList3.add(eoaVar5);
            }
        }
        this.r = eoaVarArr.length > 0;
        ((eoa) arrayList3.get(0)).a(new jx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            eoa eoaVar6 = (eoa) obj2;
            arrayList.add(eoaVar6);
            eoaVar6.a(new a31(this, eoaVar6, (byte) 5));
            eoaVar6.h();
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
