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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hpa extends o8 {
    public ArrayList A;
    public boolean B;
    public epa C;
    public oma D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public bpa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public ye6 u;
    public View v;
    public pn9 w;
    public vh6 x;
    public Boolean y;
    public boolean z;

    @Override // o8, android.widget.PopupWindow
    public void dismiss() {
        if (this.B) {
            return;
        }
        epa epaVar = this.C;
        if (epaVar != null && epaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new ag8((Object) this, this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, qx1 qx1Var, dg dgVar, View view, int i) {
        TLRPC.User b2;
        k7c k7cVar = (k7c) list.get(i);
        if (this.z) {
            return;
        }
        if (k7cVar.premium_required && !aee.h(aee.w0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.C == null) {
                this.C = new epa(this, context);
            }
            oma omaVar = this.D;
            if (omaVar != null) {
                an.r(omaVar);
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
                an.x3(windowManager, this.C, layoutParams);
                windowManager.addView(this.C, layoutParams);
            }
            if (qx1Var != null) {
                epa epaVar = this.C;
                ox1 ox1Var = qx1Var.Na;
                oma omaVar2 = new oma((Object) this, (Object) qx1Var, (byte) 4);
                nja njaVar = new nja(context, ox1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                vg0 vg0Var = njaVar.a;
                vg0Var.setImageDrawable(drawable);
                int themedColor = njaVar.getThemedColor(fqd.qj);
                njaVar.c = themedColor;
                vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                njaVar.b.setText(an.X2(oo6.M0(2131745211, null)));
                n51 n51Var = new n51(ox1Var, context, true);
                n51Var.e(oo6.M0(2131745210, null));
                n51Var.b = omaVar2;
                njaVar.setButton(n51Var);
                p51 f = p51.f(epaVar, njaVar, 1500);
                f.e.addCallback(new fpa(this, f));
                f.j();
            }
            oma omaVar3 = new oma((Object) this, (Object) windowManager, (byte) 5);
            this.D = omaVar3;
            an.i3(omaVar3, 2500L);
            return;
        }
        this.z = true;
        pn9 pn9Var = this.w;
        gpa gpaVar = (gpa) view;
        TLRPC.Peer peer = k7cVar.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) dgVar.b;
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) dgVar.c;
        wp7 wp7Var = (wp7) dgVar.d;
        float f2 = ChatActivityEnterView.s9;
        if (chatActivityEnterView.u0 == null) {
            return;
        }
        if (chatFull != null) {
            chatFull.default_send_as = peer;
        }
        chatActivityEnterView.O2(true);
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var == null || !s12Var.w0(cm3.n(peer))) {
            long j = chatActivityEnterView.I3;
            long n = cm3.n(peer);
            TLRPC.ChatFull P0 = wp7Var.P0(-j);
            if (P0 != null) {
                P0.default_send_as = wp7Var.C1(n);
                wp7Var.getMessagesStorage().T1(P0, false);
                wp7Var.getNotificationCenter().k(q28.F, Long.valueOf(j), P0.default_send_as);
            }
            b9d b9dVar = new b9d();
            b9dVar.peer = wp7Var.n1(j);
            b9dVar.send_as = wp7Var.n1(n);
            wp7Var.getConnectionsManager().sendRequest(b9dVar, new pk7(wp7Var, j, (byte) 15), 64);
        }
        int[] iArr = new int[2];
        z3b z3bVar = gpaVar.a;
        boolean isSelected = z3bVar.isSelected();
        z3bVar.getLocationInWindow(iArr);
        z3bVar.a(true, true);
        z3b z3bVar2 = new z3b(chatActivityEnterView.getContext());
        long j2 = peer.channel_id;
        if (j2 != 0) {
            TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(j2));
            if (O0 != null) {
                z3bVar2.setAvatar(O0);
            }
        } else {
            long j3 = peer.user_id;
            if (j3 != 0 && (b2 = wp7Var.b2(Long.valueOf(j3))) != null) {
                z3bVar2.setAvatar(b2);
            }
        }
        for (int i2 = 0; i2 < pn9Var.getChildCount(); i2++) {
            View childAt = pn9Var.getChildAt(i2);
            if ((childAt instanceof gpa) && childAt != gpaVar) {
                ((gpa) childAt).a.a(false, true);
            }
        }
        an.i3(new wq1(chatActivityEnterView, z3bVar2, iArr, gpaVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(a8b... a8bVarArr) {
        bpa bpaVar = this.p;
        ye6 ye6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((a8b) obj).d();
        }
        arrayList.clear();
        ye6Var.setPivotX(an.M(8.0f));
        ye6Var.setPivotY(ye6Var.getMeasuredHeight() - an.M(8.0f));
        bpaVar.setPivotX(0.0f);
        bpaVar.setPivotY(0.0f);
        ye6Var.setScaleX(1.0f);
        ye6Var.setScaleY(1.0f);
        bpaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        a8b a8bVar = new a8b(ye6Var, a8b.q);
        a8bVar.m = wr1.k(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        a8bVar.b(new fz3(this) { // from class: yoa
            public final /* synthetic */ hpa b;

            {
                this.b = this;
            }

            @Override // fz3
            public final void a(a8b a8bVar2, float f, float f2) {
                byte b = objArr2;
                hpa hpaVar = this.b;
                switch (b) {
                    case 0:
                        hpaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        hpaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        a8b a8bVar2 = new a8b(ye6Var, a8b.r);
        a8bVar2.m = wr1.k(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        a8bVar2.b(new fz3(this) { // from class: yoa
            public final /* synthetic */ hpa b;

            {
                this.b = this;
            }

            @Override // fz3
            public final void a(a8b a8bVar22, float f, float f2) {
                byte b = c;
                hpa hpaVar = this.b;
                switch (b) {
                    case 0:
                        hpaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        hpaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        dz3 dz3Var = a8b.v;
        a8b a8bVar3 = new a8b(ye6Var, dz3Var);
        a8bVar3.m = wr1.k(0.0f, 750.0f, 1.0f);
        a8b a8bVar4 = new a8b(bpaVar, dz3Var);
        a8bVar4.m = wr1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(a8bVar, a8bVar2, a8bVar3, a8bVar4));
        for (a8b a8bVar5 : a8bVarArr) {
            if (a8bVar5 != null) {
                arrayList3.add(a8bVar5);
            }
        }
        this.r = a8bVarArr.length > 0;
        ((a8b) arrayList3.get(0)).a(new yy0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            a8b a8bVar6 = (a8b) obj2;
            arrayList.add(a8bVar6);
            a8bVar6.a(new r41(this, a8bVar6, (byte) 5));
            a8bVar6.h();
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
