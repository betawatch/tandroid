// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ef5 extends qa9 {
    public final Context c;
    public final /* synthetic */ ff5 d;

    public ef5(ff5 ff5Var, Context context) {
        this.d = ff5Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        ff5 ff5Var = this.d;
        return b == ff5Var.r || b == ff5Var.n || b == ff5Var.s || b == 0;
    }

    @Override // xa9
    public final int b() {
        ff5 ff5Var = this.d;
        if (ff5Var.e) {
            return 0;
        }
        return ff5Var.x;
    }

    @Override // xa9
    public final int d(int i) {
        ff5 ff5Var = this.d;
        if (i == ff5Var.n || i == ff5Var.s || i == ff5Var.r) {
            return 0;
        }
        if (i == ff5Var.w || i == ff5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ff5 ff5Var = this.d;
        if (i2 == 0) {
            oqb oqbVar = (oqb) view;
            if (i == ff5Var.n) {
                oqbVar.b(xd6.M0(2131751719, null), true);
                return;
            } else if (i == ff5Var.s) {
                oqbVar.b(xd6.M0(2131745178, null), false);
                return;
            } else {
                if (i == ff5Var.r) {
                    oqbVar.b(xd6.M0(2131745742, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oob oobVar = (oob) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ff5Var.f;
                oobVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                oobVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        fpb fpbVar = (fpb) view;
        if (i == ff5Var.w) {
            fpbVar.setText("");
            return;
        }
        if (i == ff5Var.h) {
            TLRPC.Chat M0 = ff5Var.getMessagesController().M0(Long.valueOf(ff5Var.d));
            if (!gd2.T(M0) || M0.megagroup) {
                fpbVar.setText(xd6.M0(2131748657, null));
            } else {
                fpbVar.setText(xd6.M0(2131752350, null));
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout oqbVar = new oqb(context);
            vsb.h(xrb.d6, null, oqbVar);
            frameLayout = oqbVar;
        } else if (i != 1) {
            oob oobVar = new oob(context);
            TextView textView = new TextView(context);
            oobVar.a = textView;
            vsb.X(textView, xrb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((xd6.a0 ? 5 : 3) | 16);
            oobVar.addView(textView, rwe.d(-1, -2.0f, (xd6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            vsb.h(xrb.d6, null, oobVar);
            frameLayout = oobVar;
        } else {
            frameLayout = new fpb(context);
        }
        return new ba9(frameLayout);
    }
}
