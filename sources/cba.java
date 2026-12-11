// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cba implements oe9 {
    public final /* synthetic */ ukb a;
    public final /* synthetic */ qba b;

    public cba(qba qbaVar, ukb ukbVar) {
        this.b = qbaVar;
        this.a = ukbVar;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final li7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        qba qbaVar = this.b;
        e83 e83Var = qbaVar.s;
        int i2 = qbaVar.w;
        if (!(view instanceof bb9)) {
            return false;
        }
        final bb9 bb9Var = (bb9) view;
        ukb ukbVar = this.a;
        if (ukbVar.w == null || (storyView = ((jba) qbaVar.x.c.get(i)).b) == null || (X1 = (s1 = li7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || px2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = qbaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = rjc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        uz5 I = uz5.I(ukbVar.w, e83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(jwb.w0(jwb.h5, e83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, jh6.a0(null, null, 2131744235, str), new Runnable(this) { // from class: aba
            public final /* synthetic */ cba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                bb9 bb9Var2 = bb9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                li7 li7Var = s1;
                cba cbaVar = this.b;
                switch (b3) {
                    case 0:
                        li7Var.O1().m0(user.id, true, true);
                        qba qbaVar2 = cbaVar.b;
                        new m41(qbaVar2, qbaVar2.s).Q(R.raw.ic_ban, 36, jh6.a0(null, null, 2131744236, str3)).j();
                        bb9Var2.a(true, qbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        li7Var.O1().m0(user.id, false, true);
                        qba qbaVar3 = cbaVar.b;
                        new m41(qbaVar3, qbaVar3.s).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131744034, str3)).j();
                        bb9Var2.a(true, qbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, jh6.a0(null, null, 2131744035, str2), new Runnable(this) { // from class: aba
            public final /* synthetic */ cba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                bb9 bb9Var2 = bb9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                li7 li7Var = s1;
                cba cbaVar = this.b;
                switch (b32) {
                    case 0:
                        li7Var.O1().m0(user.id, true, true);
                        qba qbaVar2 = cbaVar.b;
                        new m41(qbaVar2, qbaVar2.s).Q(R.raw.ic_ban, 36, jh6.a0(null, null, 2131744236, str3)).j();
                        bb9Var2.a(true, qbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        li7Var.O1().m0(user.id, false, true);
                        qba qbaVar3 = cbaVar.b;
                        new m41(qbaVar3, qbaVar3.s).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131744034, str3)).j();
                        bb9Var2.a(true, qbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: bba
            public final /* synthetic */ cba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                bb9 bb9Var2 = bb9Var;
                TLRPC.User user = X1;
                li7 li7Var = s1;
                cba cbaVar = this.b;
                switch (b5) {
                    case 0:
                        li7Var.u(user.id);
                        qba qbaVar2 = cbaVar.b;
                        new m41(qbaVar2, qbaVar2.s).e(true).j();
                        bb9Var2.a(true, qbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        li7Var.O1().m0(user.id, false, true);
                        li7Var.u5(null, user.id);
                        qba qbaVar3 = cbaVar.b;
                        new m41(qbaVar3, qbaVar3.s).e(false).j();
                        bb9Var2.a(true, qbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, jh6.M0(2131753678, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, jh6.M0(2131743485, null), new Runnable(this) { // from class: bba
            public final /* synthetic */ cba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                bb9 bb9Var2 = bb9Var;
                TLRPC.User user = X1;
                li7 li7Var = s1;
                cba cbaVar = this.b;
                switch (b52) {
                    case 0:
                        li7Var.u(user.id);
                        qba qbaVar2 = cbaVar.b;
                        new m41(qbaVar2, qbaVar2.s).e(true).j();
                        bb9Var2.a(true, qbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        li7Var.O1().m0(user.id, false, true);
                        li7Var.u5(null, user.id);
                        qba qbaVar3 = cbaVar.b;
                        new m41(qbaVar3, qbaVar3.s).e(false).j();
                        bb9Var2.a(true, qbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new w78((Object) this, (Object) X1, (Object) str2, (Object) bb9Var, (Object) storyView, (byte) 20), jh6.M0(2131744260, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = pm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            x87 x87Var = new x87(qbaVar.w, 3, e83Var, qbaVar.getContext(), arrayList);
            x87Var.setOnClickListener(new n15(this, arrayList, I, (byte) 21));
            I.q(x87Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            qbaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
