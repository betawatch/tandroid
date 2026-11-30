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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class oaa extends m8 {
    public boolean A;
    public laa B;
    public x9a C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public iaa o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public f36 t;
    public View u;
    public l99 v;
    public a66 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override // m8, android.widget.PopupWindow
    public void dismiss() {
        if (this.A) {
            return;
        }
        laa laaVar = this.B;
        if (laaVar != null && laaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new xf8((Object) this, this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, cv1 cv1Var, he heVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (this.y) {
            return;
        }
        byte b = 2;
        byte b2 = 1;
        if (tL_sendAsPeer.premium_required && !pdc.h(pdc.t0).p()) {
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (this.B == null) {
                this.B = new laa(this, context);
            }
            x9a x9aVar = this.C;
            if (x9aVar != null) {
                gl.r(x9aVar);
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
                gl.t3(windowManager, this.B, layoutParams);
                windowManager.addView(this.B, layoutParams);
            }
            if (cv1Var != null) {
                laa laaVar = this.B;
                av1 av1Var = cv1Var.Ca;
                x9a x9aVar2 = new x9a(this, cv1Var, b2);
                u4a u4aVar = new u4a(context, av1Var);
                Drawable drawable = context.getDrawable(R.drawable.msg_premium_prolfilestar);
                de0 de0Var = u4aVar.a;
                de0Var.setImageDrawable(drawable);
                int themedColor = u4aVar.getThemedColor(pqb.yj);
                u4aVar.c = themedColor;
                de0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                u4aVar.b.setText(gl.T2(sc6.M0(2131745375, null)));
                u21 u21Var = new u21(av1Var, context, true);
                u21Var.e(sc6.M0(2131745374, null));
                u21Var.b = x9aVar2;
                u4aVar.setButton(u21Var);
                w21 f = w21.f(laaVar, u4aVar, 1500);
                f.e.addCallback(new maa(this, f));
                f.j();
            }
            x9a x9aVar3 = new x9a(this, windowManager, b);
            this.C = x9aVar3;
            gl.e3(x9aVar3, 2500L);
            return;
        }
        this.y = true;
        l99 l99Var = this.v;
        naa naaVar = (naa) view;
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) heVar.b;
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) heVar.c;
        ce7 ce7Var = (ce7) heVar.d;
        int i2 = ChatActivityEnterView.X7;
        if (chatActivityEnterView.r0 == null) {
            return;
        }
        if (chatFull != null) {
            chatFull.default_send_as = peer;
        }
        chatActivityEnterView.I2(true);
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var == null || !az1Var.H0(fg3.n(peer))) {
            long j = chatActivityEnterView.F3;
            long n = fg3.n(peer);
            TLRPC.ChatFull N0 = ce7Var.N0(-j);
            if (N0 != null) {
                N0.default_send_as = ce7Var.y1(n);
                ce7Var.getMessagesStorage().P1(N0, false);
                ce7Var.getNotificationCenter().k(ep7.F, Long.valueOf(j), N0.default_send_as);
            }
            TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
            tL_messages_saveDefaultSendAs.peer = ce7Var.j1(j);
            tL_messages_saveDefaultSendAs.send_as = ce7Var.j1(n);
            ce7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new l87(ce7Var, j, (byte) 16), 64);
        }
        int[] iArr = new int[2];
        ioa ioaVar = naaVar.a;
        boolean isSelected = ioaVar.isSelected();
        ioaVar.getLocationInWindow(iArr);
        ioaVar.a(true, true);
        ioa ioaVar2 = new ioa(chatActivityEnterView.getContext());
        long j2 = peer.channel_id;
        if (j2 != 0) {
            TLRPC.Chat M0 = ce7Var.M0(Long.valueOf(j2));
            if (M0 != null) {
                ioaVar2.setAvatar(M0);
            }
        } else {
            long j3 = peer.user_id;
            if (j3 != 0 && (X1 = ce7Var.X1(Long.valueOf(j3))) != null) {
                ioaVar2.setAvatar(X1);
            }
        }
        for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
            View childAt = l99Var.getChildAt(i3);
            if ((childAt instanceof naa) && childAt != naaVar) {
                ((naa) childAt).a.a(false, true);
            }
        }
        gl.e3(new co1(chatActivityEnterView, ioaVar2, iArr, naaVar, (byte) 3), isSelected ? 0L : 200L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(hsa... hsaVarArr) {
        iaa iaaVar = this.o;
        f36 f36Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((hsa) obj).d();
        }
        arrayList.clear();
        f36Var.setPivotX(gl.M(8.0f));
        f36Var.setPivotY(f36Var.getMeasuredHeight() - gl.M(8.0f));
        iaaVar.setPivotX(0.0f);
        iaaVar.setPivotY(0.0f);
        f36Var.setScaleX(1.0f);
        f36Var.setScaleY(1.0f);
        iaaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        hsa hsaVar = new hsa(f36Var, hsa.q);
        hsaVar.m = dp1.j(0.25f, 750.0f, 1.0f);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        hsaVar.b(new at3(this) { // from class: faa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // at3
            public final void a(hsa hsaVar2, float f, float f2) {
                byte b = objArr2;
                oaa oaaVar = this.b;
                switch (b) {
                    case 0:
                        oaaVar.o.setScaleX(1.0f / f);
                        break;
                    default:
                        oaaVar.o.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        hsa hsaVar2 = new hsa(f36Var, hsa.r);
        hsaVar2.m = dp1.j(0.25f, 750.0f, 1.0f);
        final char c = 1 == true ? 1 : 0;
        hsaVar2.b(new at3(this) { // from class: faa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // at3
            public final void a(hsa hsaVar22, float f, float f2) {
                byte b = c;
                oaa oaaVar = this.b;
                switch (b) {
                    case 0:
                        oaaVar.o.setScaleX(1.0f / f);
                        break;
                    default:
                        oaaVar.o.setScaleY(1.0f / f);
                        break;
                }
            }
        });
        ys3 ys3Var = hsa.v;
        hsa hsaVar3 = new hsa(f36Var, ys3Var);
        hsaVar3.m = dp1.j(0.0f, 750.0f, 1.0f);
        hsa hsaVar4 = new hsa(iaaVar, ys3Var);
        hsaVar4.m = dp1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(hsaVar, hsaVar2, hsaVar3, hsaVar4));
        for (hsa hsaVar5 : hsaVarArr) {
            if (hsaVar5 != null) {
                arrayList3.add(hsaVar5);
            }
        }
        this.q = hsaVarArr.length > 0;
        ((hsa) arrayList3.get(0)).a(new iw0(this, (byte) 8));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            hsa hsaVar6 = (hsa) obj2;
            arrayList.add(hsaVar6);
            hsaVar6.a(new y11(this, hsaVar6, (byte) 6));
            hsaVar6.h();
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
