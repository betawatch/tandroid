// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class oba implements af9 {
    public final /* synthetic */ qkb a;
    public final /* synthetic */ cca b;

    public oba(cca ccaVar, qkb qkbVar) {
        this.b = ccaVar;
        this.a = qkbVar;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        final zrc zrcVar;
        final gj7 w1;
        final qzc b2;
        boolean z;
        x7c c;
        cca ccaVar = this.b;
        x73 x73Var = ccaVar.s;
        int i2 = ccaVar.w;
        if (!(view instanceof sb9)) {
            return false;
        }
        final sb9 sb9Var = (sb9) view;
        qkb qkbVar = this.a;
        if (qkbVar.w == null || (zrcVar = ((vba) ccaVar.x.c.get(i)).b) == null || (b2 = (w1 = gj7.w1(i2)).b2(Long.valueOf(zrcVar.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || hx2.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = ccaVar.b(zrcVar);
        boolean M = w1.S1().M(zrcVar);
        boolean D = n6f.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        g16 I = g16.I(qkbVar.w, x73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(aje.u0(aje.b5, x73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ki6.a0(null, null, 2131744112, str), new Runnable(this) { // from class: mba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                zrc zrcVar2 = zrcVar;
                sb9 sb9Var2 = sb9Var;
                String str3 = str2;
                qzc qzcVar = b2;
                gj7 gj7Var = w1;
                oba obaVar = this.b;
                switch (b4) {
                    case 0:
                        gj7Var.S1().m0(qzcVar.id, true, true);
                        cca ccaVar2 = obaVar.b;
                        new u41(ccaVar2, ccaVar2.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131744113, str3)).j();
                        sb9Var2.a(true, ccaVar2.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        gj7Var.S1().m0(qzcVar.id, false, true);
                        cca ccaVar3 = obaVar.b;
                        new u41(ccaVar3, ccaVar3.s).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131743911, str3)).j();
                        sb9Var2.a(true, ccaVar3.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, ki6.a0(null, null, 2131743912, str2), new Runnable(this) { // from class: mba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                zrc zrcVar2 = zrcVar;
                sb9 sb9Var2 = sb9Var;
                String str3 = str2;
                qzc qzcVar = b2;
                gj7 gj7Var = w1;
                oba obaVar = this.b;
                switch (b42) {
                    case 0:
                        gj7Var.S1().m0(qzcVar.id, true, true);
                        cca ccaVar2 = obaVar.b;
                        new u41(ccaVar2, ccaVar2.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131744113, str3)).j();
                        sb9Var2.a(true, ccaVar2.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        gj7Var.S1().m0(qzcVar.id, false, true);
                        cca ccaVar3 = obaVar.b;
                        new u41(ccaVar3, ccaVar3.s).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131743911, str3)).j();
                        sb9Var2.a(true, ccaVar3.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: nba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                zrc zrcVar2 = zrcVar;
                sb9 sb9Var2 = sb9Var;
                qzc qzcVar = b2;
                gj7 gj7Var = w1;
                oba obaVar = this.b;
                switch (b6) {
                    case 0:
                        gj7Var.u(qzcVar.id);
                        cca ccaVar2 = obaVar.b;
                        new u41(ccaVar2, ccaVar2.s).e(true).j();
                        sb9Var2.a(true, ccaVar2.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        gj7Var.S1().m0(qzcVar.id, false, true);
                        gj7Var.A5(null, qzcVar.id);
                        cca ccaVar3 = obaVar.b;
                        new u41(ccaVar3, ccaVar3.s).e(false).j();
                        sb9Var2.a(true, ccaVar3.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ki6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, ki6.M0(2131743360, null), new Runnable(this) { // from class: nba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                zrc zrcVar2 = zrcVar;
                sb9 sb9Var2 = sb9Var;
                qzc qzcVar = b2;
                gj7 gj7Var = w1;
                oba obaVar = this.b;
                switch (b62) {
                    case 0:
                        gj7Var.u(qzcVar.id);
                        cca ccaVar2 = obaVar.b;
                        new u41(ccaVar2, ccaVar2.s).e(true).j();
                        sb9Var2.a(true, ccaVar2.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        gj7Var.S1().m0(qzcVar.id, false, true);
                        gj7Var.A5(null, qzcVar.id);
                        cca ccaVar3 = obaVar.b;
                        new u41(ccaVar3, ccaVar3.s).e(false).j();
                        sb9Var2.a(true, ccaVar3.b(zrcVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new ml7(this, b2, str2, sb9Var, zrcVar, (byte) 22), ki6.M0(2131744137, null), z3 && !D, true);
        TLRPC.Reaction reaction = zrcVar.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = cn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            t97 t97Var = new t97(ccaVar.w, 3, x73Var, ccaVar.getContext(), arrayList);
            t97Var.setOnClickListener(new k35(this, arrayList, I, (byte) 21));
            I.q(t97Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            ccaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
