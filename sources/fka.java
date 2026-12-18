// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fka implements rm9 {
    public final /* synthetic */ kub a;
    public final /* synthetic */ uka b;

    public fka(uka ukaVar, kub kubVar) {
        this.b = ukaVar;
        this.a = kubVar;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ep7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        uka ukaVar = this.b;
        y93 y93Var = ukaVar.s;
        int i2 = ukaVar.w;
        if (!(view instanceof ej9)) {
            return false;
        }
        final ej9 ej9Var = (ej9) view;
        kub kubVar = this.a;
        if (kubVar.w == null || (storyView = ((nka) ukaVar.x.c.get(i)).b) == null || (X1 = (s1 = ep7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.C0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || gz2.r(i2).j0.get(Long.valueOf(X1.id)) != null;
        boolean b = ukaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = muc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        y56 I = y56.I(kubVar.w, y93Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(j6c.u0(j6c.b5, y93Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, on6.a0(null, null, 2131744183, str), new Runnable(this) { // from class: dka
            public final /* synthetic */ fka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                ej9 ej9Var2 = ej9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ep7 ep7Var = s1;
                fka fkaVar = this.b;
                switch (b3) {
                    case 0:
                        ep7Var.O1().m0(user.id, true, true);
                        uka ukaVar2 = fkaVar.b;
                        new d51(ukaVar2, ukaVar2.s).Q(R.raw.ic_ban, 36, on6.a0(null, null, 2131744184, str3)).j();
                        ej9Var2.a(true, ukaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ep7Var.O1().m0(user.id, false, true);
                        uka ukaVar3 = fkaVar.b;
                        new d51(ukaVar3, ukaVar3.s).Q(R.raw.contact_check, 36, on6.a0(null, null, 2131743982, str3)).j();
                        ej9Var2.a(true, ukaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, on6.a0(null, null, 2131743983, str2), new Runnable(this) { // from class: dka
            public final /* synthetic */ fka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                ej9 ej9Var2 = ej9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ep7 ep7Var = s1;
                fka fkaVar = this.b;
                switch (b32) {
                    case 0:
                        ep7Var.O1().m0(user.id, true, true);
                        uka ukaVar2 = fkaVar.b;
                        new d51(ukaVar2, ukaVar2.s).Q(R.raw.ic_ban, 36, on6.a0(null, null, 2131744184, str3)).j();
                        ej9Var2.a(true, ukaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ep7Var.O1().m0(user.id, false, true);
                        uka ukaVar3 = fkaVar.b;
                        new d51(ukaVar3, ukaVar3.s).Q(R.raw.contact_check, 36, on6.a0(null, null, 2131743982, str3)).j();
                        ej9Var2.a(true, ukaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: eka
            public final /* synthetic */ fka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                ej9 ej9Var2 = ej9Var;
                TLRPC.User user = X1;
                ep7 ep7Var = s1;
                fka fkaVar = this.b;
                switch (b5) {
                    case 0:
                        ep7Var.u(user.id);
                        uka ukaVar2 = fkaVar.b;
                        new d51(ukaVar2, ukaVar2.s).e(true).j();
                        ej9Var2.a(true, ukaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ep7Var.O1().m0(user.id, false, true);
                        ep7Var.u5(null, user.id);
                        uka ukaVar3 = fkaVar.b;
                        new d51(ukaVar3, ukaVar3.s).e(false).j();
                        ej9Var2.a(true, ukaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, on6.M0(2131753678, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, on6.M0(2131743433, null), new Runnable(this) { // from class: eka
            public final /* synthetic */ fka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                ej9 ej9Var2 = ej9Var;
                TLRPC.User user = X1;
                ep7 ep7Var = s1;
                fka fkaVar = this.b;
                switch (b52) {
                    case 0:
                        ep7Var.u(user.id);
                        uka ukaVar2 = fkaVar.b;
                        new d51(ukaVar2, ukaVar2.s).e(true).j();
                        ej9Var2.a(true, ukaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ep7Var.O1().m0(user.id, false, true);
                        ep7Var.u5(null, user.id);
                        uka ukaVar3 = fkaVar.b;
                        new d51(ukaVar3, ukaVar3.s).e(false).j();
                        ej9Var2.a(true, ukaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new uf8((Object) this, (Object) X1, (Object) str2, (Object) ej9Var, (Object) storyView, (byte) 20), on6.M0(2131744208, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = rm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            of7 of7Var = new of7(ukaVar.w, 3, y93Var, ukaVar.getContext(), arrayList);
            of7Var.setOnClickListener(new i65(this, arrayList, I, (byte) 21));
            I.q(of7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            ukaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
