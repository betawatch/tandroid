// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ae5 extends k99 {
    public final Context c;
    public final /* synthetic */ be5 d;

    public ae5(be5 be5Var, Context context) {
        this.d = be5Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        be5 be5Var = this.d;
        return b == be5Var.r || b == be5Var.n || b == be5Var.s || b == 0;
    }

    @Override // r99
    public final int b() {
        be5 be5Var = this.d;
        if (be5Var.e) {
            return 0;
        }
        return be5Var.x;
    }

    @Override // r99
    public final int d(int i) {
        be5 be5Var = this.d;
        if (i == be5Var.n || i == be5Var.s || i == be5Var.r) {
            return 0;
        }
        if (i == be5Var.w || i == be5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        be5 be5Var = this.d;
        if (i2 == 0) {
            gpb gpbVar = (gpb) view;
            if (i == be5Var.n) {
                gpbVar.b(sc6.M0(2131751719, null), true);
                return;
            } else if (i == be5Var.s) {
                gpbVar.b(sc6.M0(2131745178, null), false);
                return;
            } else {
                if (i == be5Var.r) {
                    gpbVar.b(sc6.M0(2131745742, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                gnb gnbVar = (gnb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = be5Var.f;
                gnbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                gnbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        xnb xnbVar = (xnb) view;
        if (i == be5Var.w) {
            xnbVar.setText("");
            return;
        }
        if (i == be5Var.h) {
            TLRPC.Chat M0 = be5Var.getMessagesController().M0(Long.valueOf(be5Var.d));
            if (!fd2.T(M0) || M0.megagroup) {
                xnbVar.setText(sc6.M0(2131748657, null));
            } else {
                xnbVar.setText(sc6.M0(2131752350, null));
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout gpbVar = new gpb(context);
            nrb.h(pqb.d6, null, gpbVar);
            frameLayout = gpbVar;
        } else if (i != 1) {
            gnb gnbVar = new gnb(context);
            TextView textView = new TextView(context);
            gnbVar.a = textView;
            nrb.X(textView, pqb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((sc6.a0 ? 5 : 3) | 16);
            gnbVar.addView(textView, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            nrb.h(pqb.d6, null, gnbVar);
            frameLayout = gnbVar;
        } else {
            frameLayout = new xnb(context);
        }
        return new v89(frameLayout);
    }
}
