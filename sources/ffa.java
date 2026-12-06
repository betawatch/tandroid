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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ffa extends o8 {
    public ArrayList A;
    public boolean B;
    public cfa C;
    public b4a D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public zea p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public p66 u;
    public View v;
    public ce9 w;
    public l96 x;
    public Boolean y;
    public boolean z;

    @Override // o8, android.widget.PopupWindow
    public void dismiss() {
        if (this.B) {
            return;
        }
        cfa cfaVar = this.C;
        if (cfaVar != null && cfaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new li8((Object) this, this.C.getContext().getSystemService("window"), (byte) 17));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, gw1 gw1Var, we weVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (this.z) {
            return;
        }
        if (tL_sendAsPeer.premium_required && !uic.h(uic.t0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.C == null) {
                this.C = new cfa(this, context);
            }
            b4a b4aVar = this.D;
            if (b4aVar != null) {
                ul.r(b4aVar);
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
                ul.u3(windowManager, this.C, layoutParams);
                windowManager.addView(this.C, layoutParams);
            }
            if (gw1Var != null) {
                cfa cfaVar = this.C;
                ew1 ew1Var = gw1Var.Da;
                b4a b4aVar2 = new b4a((Object) this, (Object) gw1Var, (byte) 13);
                m9a m9aVar = new m9a(context, ew1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                gf0 gf0Var = m9aVar.a;
                gf0Var.setImageDrawable(drawable);
                int themedColor = m9aVar.getThemedColor(svb.wj);
                m9aVar.c = themedColor;
                gf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                m9aVar.b.setText(ul.U2(fg6.M0(2131745328, null)));
                x31 x31Var = new x31(ew1Var, context, true);
                x31Var.e(fg6.M0(2131745327, null));
                x31Var.b = b4aVar2;
                m9aVar.setButton(x31Var);
                z31 f = z31.f(cfaVar, m9aVar, 1500);
                f.e.addCallback(new dfa(this, f));
                f.j();
            }
            b4a b4aVar3 = new b4a((Object) this, (Object) windowManager, (byte) 14);
            this.D = b4aVar3;
            ul.f3(b4aVar3, 2500L);
            return;
        }
        this.z = true;
        ce9 ce9Var = this.w;
        efa efaVar = (efa) view;
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) weVar.b;
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) weVar.c;
        qh7 qh7Var = (qh7) weVar.d;
        int i2 = ChatActivityEnterView.W7;
        if (chatActivityEnterView.r0 == null) {
            return;
        }
        if (chatFull != null) {
            chatFull.default_send_as = peer;
        }
        chatActivityEnterView.F2(true);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var == null || !e02Var.L0(ai3.n(peer))) {
            long j = chatActivityEnterView.F3;
            long n = ai3.n(peer);
            TLRPC.ChatFull N0 = qh7Var.N0(-j);
            if (N0 != null) {
                N0.default_send_as = qh7Var.y1(n);
                qh7Var.getMessagesStorage().Q1(N0, false);
                qh7Var.getNotificationCenter().k(yt7.F, Long.valueOf(j), N0.default_send_as);
            }
            TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
            tL_messages_saveDefaultSendAs.peer = qh7Var.j1(j);
            tL_messages_saveDefaultSendAs.send_as = qh7Var.j1(n);
            qh7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new ac7(qh7Var, j, (byte) 16), 64);
        }
        int[] iArr = new int[2];
        lta ltaVar = efaVar.a;
        boolean isSelected = ltaVar.isSelected();
        ltaVar.getLocationInWindow(iArr);
        ltaVar.a(true, true);
        lta ltaVar2 = new lta(chatActivityEnterView.getContext());
        long j2 = peer.channel_id;
        if (j2 != 0) {
            TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(j2));
            if (M0 != null) {
                ltaVar2.setAvatar(M0);
            }
        } else {
            long j3 = peer.user_id;
            if (j3 != 0 && (X1 = qh7Var.X1(Long.valueOf(j3))) != null) {
                ltaVar2.setAvatar(X1);
            }
        }
        for (int i3 = 0; i3 < ce9Var.getChildCount(); i3++) {
            View childAt = ce9Var.getChildAt(i3);
            if ((childAt instanceof efa) && childAt != efaVar) {
                ((efa) childAt).a.a(false, true);
            }
        }
        ul.f3(new jp1(chatActivityEnterView, ltaVar2, iArr, efaVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(jxa... jxaVarArr) {
        zea zeaVar = this.p;
        p66 p66Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((jxa) obj).d();
        }
        arrayList.clear();
        p66Var.setPivotX(ul.M(8.0f));
        p66Var.setPivotY(p66Var.getMeasuredHeight() - ul.M(8.0f));
        zeaVar.setPivotX(0.0f);
        zeaVar.setPivotY(0.0f);
        p66Var.setScaleX(1.0f);
        p66Var.setScaleY(1.0f);
        zeaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        jxa jxaVar = new jxa(p66Var, jxa.q);
        jxaVar.m = iq1.l(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        jxaVar.b(new yu3(this) { // from class: wea
            public final /* synthetic */ ffa b;

            {
                this.b = this;
            }

            @Override // yu3
            public final void a(jxa jxaVar2, float f, float f2) {
                byte b = objArr2;
                ffa ffaVar = this.b;
                switch (b) {
                    case 0:
                        ffaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        ffaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        jxa jxaVar2 = new jxa(p66Var, jxa.r);
        jxaVar2.m = iq1.l(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        jxaVar2.b(new yu3(this) { // from class: wea
            public final /* synthetic */ ffa b;

            {
                this.b = this;
            }

            @Override // yu3
            public final void a(jxa jxaVar22, float f, float f2) {
                byte b = c;
                ffa ffaVar = this.b;
                switch (b) {
                    case 0:
                        ffaVar.p.setScaleX(1.0f / f);
                        break;
                    default:
                        ffaVar.p.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        wu3 wu3Var = jxa.v;
        jxa jxaVar3 = new jxa(p66Var, wu3Var);
        jxaVar3.m = iq1.l(0.0f, 750.0f, 1.0f);
        jxa jxaVar4 = new jxa(zeaVar, wu3Var);
        jxaVar4.m = iq1.l(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(jxaVar, jxaVar2, jxaVar3, jxaVar4));
        for (jxa jxaVar5 : jxaVarArr) {
            if (jxaVar5 != null) {
                arrayList3.add(jxaVar5);
            }
        }
        this.r = jxaVarArr.length > 0;
        ((jxa) arrayList3.get(0)).a(new lx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            jxa jxaVar6 = (jxa) obj2;
            arrayList.add(jxaVar6);
            jxaVar6.a(new b31(this, jxaVar6, (byte) 5));
            jxaVar6.h();
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
