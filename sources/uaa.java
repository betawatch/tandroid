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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class uaa extends m8 {
    public boolean A;
    public raa B;
    public naa C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public oaa o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public a46 t;
    public View u;
    public u99 v;
    public v66 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override // m8, android.widget.PopupWindow
    public void dismiss() {
        if (this.A) {
            return;
        }
        raa raaVar = this.B;
        if (raaVar != null && raaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new gg8((Object) this, this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, zv1 zv1Var, jf jfVar, View view, int i) {
        TLRPC.User Y1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (this.y) {
            return;
        }
        byte b = 0;
        if (tL_sendAsPeer.premium_required && !aec.h(aec.t0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.B == null) {
                this.B = new raa(this, context);
            }
            naa naaVar = this.C;
            if (naaVar != null) {
                hm.r(naaVar);
            }
            if (this.B.getParent() == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.format = -3;
                layoutParams.type = 99;
                layoutParams.flags |= TLObject.FLAG_31;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                hm.s3(windowManager, this.B, layoutParams);
                windowManager.addView(this.B, layoutParams);
            }
            if (zv1Var != null) {
                raa raaVar = this.B;
                xv1 xv1Var = zv1Var.Ca;
                op9 op9Var = new op9(this, zv1Var, (byte) 29);
                b5a b5aVar = new b5a(context, xv1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                df0 df0Var = b5aVar.a;
                df0Var.setImageDrawable(drawable);
                int themedColor = b5aVar.getThemedColor(brb.yj);
                b5aVar.c = themedColor;
                df0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                b5aVar.b.setText(hm.S2(nd6.M0(2131745351, null)));
                t31 t31Var = new t31(xv1Var, context, true);
                t31Var.e(nd6.M0(2131745350, null));
                t31Var.b = op9Var;
                b5aVar.setButton(t31Var);
                v31 f = v31.f(raaVar, b5aVar, 1500);
                f.e.addCallback(new saa(this, f));
                f.j();
            }
            naa naaVar2 = new naa(this, windowManager, b);
            this.C = naaVar2;
            hm.d3(naaVar2, 2500L);
            return;
        }
        this.y = true;
        u99 u99Var = this.v;
        taa taaVar = (taa) view;
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) jfVar.b;
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) jfVar.c;
        ye7 ye7Var = (ye7) jfVar.d;
        int i2 = ChatActivityEnterView.f8;
        if (chatActivityEnterView.r0 == null) {
            return;
        }
        if (chatFull != null) {
            chatFull.default_send_as = peer;
        }
        chatActivityEnterView.M2(true);
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var == null || !xz1Var.F0(fh3.n(peer))) {
            long j = chatActivityEnterView.F3;
            long n = fh3.n(peer);
            TLRPC.ChatFull O0 = ye7Var.O0(-j);
            if (O0 != null) {
                O0.default_send_as = ye7Var.z1(n);
                ye7Var.getMessagesStorage().P1(O0, false);
                ye7Var.getNotificationCenter().k(op7.F, Long.valueOf(j), O0.default_send_as);
            }
            TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
            tL_messages_saveDefaultSendAs.peer = ye7Var.k1(j);
            tL_messages_saveDefaultSendAs.send_as = ye7Var.k1(n);
            ye7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new h97(ye7Var, j, (byte) 16), 64);
        }
        int[] iArr = new int[2];
        qoa qoaVar = taaVar.a;
        boolean isSelected = qoaVar.isSelected();
        qoaVar.getLocationInWindow(iArr);
        qoaVar.a(true, true);
        qoa qoaVar2 = new qoa(chatActivityEnterView.getContext());
        long j2 = peer.channel_id;
        if (j2 != 0) {
            TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(j2));
            if (N0 != null) {
                qoaVar2.setAvatar(N0);
            }
        } else {
            long j3 = peer.user_id;
            if (j3 != 0 && (Y1 = ye7Var.Y1(Long.valueOf(j3))) != null) {
                qoaVar2.setAvatar(Y1);
            }
        }
        for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
            View childAt = u99Var.getChildAt(i3);
            if ((childAt instanceof taa) && childAt != taaVar) {
                ((taa) childAt).a.a(false, true);
            }
        }
        hm.d3(new bp1(chatActivityEnterView, qoaVar2, iArr, taaVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(qsa... qsaVarArr) {
        oaa oaaVar = this.o;
        a46 a46Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((qsa) obj).d();
        }
        arrayList.clear();
        a46Var.setPivotX(hm.L(8.0f));
        a46Var.setPivotY(a46Var.getMeasuredHeight() - hm.L(8.0f));
        oaaVar.setPivotX(0.0f);
        oaaVar.setPivotY(0.0f);
        a46Var.setScaleX(1.0f);
        a46Var.setScaleY(1.0f);
        oaaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        qsa qsaVar = new qsa(a46Var, qsa.q);
        qsaVar.m = bq1.j(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        qsaVar.b(new zt3(this) { // from class: kaa
            public final /* synthetic */ uaa b;

            {
                this.b = this;
            }

            @Override // zt3
            public final void a(qsa qsaVar2, float f, float f2) {
                byte b = objArr2;
                uaa uaaVar = this.b;
                switch (b) {
                    case 0:
                        uaaVar.o.setScaleX(1.0f / f);
                        break;
                    default:
                        uaaVar.o.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        qsa qsaVar2 = new qsa(a46Var, qsa.r);
        qsaVar2.m = bq1.j(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        qsaVar2.b(new zt3(this) { // from class: kaa
            public final /* synthetic */ uaa b;

            {
                this.b = this;
            }

            @Override // zt3
            public final void a(qsa qsaVar22, float f, float f2) {
                byte b = c;
                uaa uaaVar = this.b;
                switch (b) {
                    case 0:
                        uaaVar.o.setScaleX(1.0f / f);
                        break;
                    default:
                        uaaVar.o.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        xt3 xt3Var = qsa.v;
        qsa qsaVar3 = new qsa(a46Var, xt3Var);
        qsaVar3.m = bq1.j(0.0f, 750.0f, 1.0f);
        qsa qsaVar4 = new qsa(oaaVar, xt3Var);
        qsaVar4.m = bq1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(qsaVar, qsaVar2, qsaVar3, qsaVar4));
        for (qsa qsaVar5 : qsaVarArr) {
            if (qsaVar5 != null) {
                arrayList3.add(qsaVar5);
            }
        }
        this.q = qsaVarArr.length > 0;
        ((qsa) arrayList3.get(0)).a(new hx0(this, (byte) 8));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            qsa qsaVar6 = (qsa) obj2;
            arrayList.add(qsaVar6);
            qsaVar6.a(new x21(this, qsaVar6, (byte) 6));
            qsaVar6.h();
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
