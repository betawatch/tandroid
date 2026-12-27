// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qla implements eo9 {
    public final /* synthetic */ ewb a;
    public final /* synthetic */ ema b;

    public qla(ema emaVar, ewb ewbVar) {
        this.b = emaVar;
        this.a = ewbVar;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final kq7 w1;
        final TLRPC.User b2;
        boolean z;
        TLRPC.InputStickerSet c;
        ema emaVar = this.b;
        ua3 ua3Var = emaVar.s;
        int i2 = emaVar.w;
        if (!(view instanceof tk9)) {
            return false;
        }
        final tk9 tk9Var = (tk9) view;
        ewb ewbVar = this.a;
        if (ewbVar.w == null || (storyView = ((xla) emaVar.x.c.get(i)).b) == null || (b2 = (w1 = kq7.w1(i2)).b2(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || b03.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = emaVar.b(storyView);
        boolean M = w1.S1().M(storyView);
        boolean D = zfe.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        y66 I = y66.I(ewbVar.w, ua3Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(ord.u0(ord.b5, ua3Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, qo6.a0(null, null, 2131744112, str), new Runnable(this) { // from class: ola
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                TL_stories.StoryView storyView2 = storyView;
                tk9 tk9Var2 = tk9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                kq7 kq7Var = w1;
                qla qlaVar = this.b;
                switch (b4) {
                    case 0:
                        kq7Var.S1().m0(user.id, true, true);
                        ema emaVar2 = qlaVar.b;
                        new x51(emaVar2, emaVar2.s).Q(R.raw.ic_ban, 36, qo6.a0(null, null, 2131744113, str3)).j();
                        tk9Var2.a(true, emaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kq7Var.S1().m0(user.id, false, true);
                        ema emaVar3 = qlaVar.b;
                        new x51(emaVar3, emaVar3.s).Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131743911, str3)).j();
                        tk9Var2.a(true, emaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, qo6.a0(null, null, 2131743912, str2), new Runnable(this) { // from class: ola
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                TL_stories.StoryView storyView2 = storyView;
                tk9 tk9Var2 = tk9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                kq7 kq7Var = w1;
                qla qlaVar = this.b;
                switch (b42) {
                    case 0:
                        kq7Var.S1().m0(user.id, true, true);
                        ema emaVar2 = qlaVar.b;
                        new x51(emaVar2, emaVar2.s).Q(R.raw.ic_ban, 36, qo6.a0(null, null, 2131744113, str3)).j();
                        tk9Var2.a(true, emaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kq7Var.S1().m0(user.id, false, true);
                        ema emaVar3 = qlaVar.b;
                        new x51(emaVar3, emaVar3.s).Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131743911, str3)).j();
                        tk9Var2.a(true, emaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: pla
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                TL_stories.StoryView storyView2 = storyView;
                tk9 tk9Var2 = tk9Var;
                TLRPC.User user = b2;
                kq7 kq7Var = w1;
                qla qlaVar = this.b;
                switch (b6) {
                    case 0:
                        kq7Var.u(user.id);
                        ema emaVar2 = qlaVar.b;
                        new x51(emaVar2, emaVar2.s).e(true).j();
                        tk9Var2.a(true, emaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kq7Var.S1().m0(user.id, false, true);
                        kq7Var.A5(null, user.id);
                        ema emaVar3 = qlaVar.b;
                        new x51(emaVar3, emaVar3.s).e(false).j();
                        tk9Var2.a(true, emaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, qo6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, qo6.M0(2131743360, null), new Runnable(this) { // from class: pla
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                TL_stories.StoryView storyView2 = storyView;
                tk9 tk9Var2 = tk9Var;
                TLRPC.User user = b2;
                kq7 kq7Var = w1;
                qla qlaVar = this.b;
                switch (b62) {
                    case 0:
                        kq7Var.u(user.id);
                        ema emaVar2 = qlaVar.b;
                        new x51(emaVar2, emaVar2.s).e(true).j();
                        tk9Var2.a(true, emaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kq7Var.S1().m0(user.id, false, true);
                        kq7Var.A5(null, user.id);
                        ema emaVar3 = qlaVar.b;
                        new x51(emaVar3, emaVar3.s).e(false).j();
                        tk9Var2.a(true, emaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new qs7(this, b2, str2, tk9Var, storyView, (byte) 22), qo6.M0(2131744137, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = pn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            rg7 rg7Var = new rg7(emaVar.w, 3, ua3Var, emaVar.getContext(), arrayList);
            rg7Var.setOnClickListener(new l75(this, arrayList, I, (byte) 21));
            I.q(rg7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            emaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
