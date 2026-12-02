// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class h8a implements kb9 {
    public final /* synthetic */ ohb a;
    public final /* synthetic */ v8a b;

    public h8a(v8a v8aVar, ohb ohbVar) {
        this.b = v8aVar;
        this.a = ohbVar;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final fg7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        v8a v8aVar = this.b;
        d73 d73Var = v8aVar.s;
        int i2 = v8aVar.w;
        if (!(view instanceof v79)) {
            return false;
        }
        final v79 v79Var = (v79) view;
        ohb ohbVar = this.a;
        if (ohbVar.w == null || (storyView = ((o8a) v8aVar.x.c.get(i)).b) == null || (X1 = (s1 = fg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || pw2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = v8aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = rgc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        hx5 I = hx5.I(ohbVar.w, d73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(etb.v0(etb.h5, d73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ue6.a0(null, null, 2131744303, str), new Runnable(this) { // from class: f8a
            public final /* synthetic */ h8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                v79 v79Var2 = v79Var;
                String str3 = str2;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                h8a h8aVar = this.b;
                switch (b3) {
                    case 0:
                        fg7Var.O1().m0(user.id, true, true);
                        v8a v8aVar2 = h8aVar.b;
                        new p31(v8aVar2, v8aVar2.s).Q(R.raw.ic_ban, 36, ue6.a0(null, null, 2131744304, str3)).j();
                        v79Var2.a(true, v8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        v8a v8aVar3 = h8aVar.b;
                        new p31(v8aVar3, v8aVar3.s).Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131744102, str3)).j();
                        v79Var2.a(true, v8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, ue6.a0(null, null, 2131744103, str2), new Runnable(this) { // from class: f8a
            public final /* synthetic */ h8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                v79 v79Var2 = v79Var;
                String str3 = str2;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                h8a h8aVar = this.b;
                switch (b32) {
                    case 0:
                        fg7Var.O1().m0(user.id, true, true);
                        v8a v8aVar2 = h8aVar.b;
                        new p31(v8aVar2, v8aVar2.s).Q(R.raw.ic_ban, 36, ue6.a0(null, null, 2131744304, str3)).j();
                        v79Var2.a(true, v8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        v8a v8aVar3 = h8aVar.b;
                        new p31(v8aVar3, v8aVar3.s).Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131744102, str3)).j();
                        v79Var2.a(true, v8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: g8a
            public final /* synthetic */ h8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                v79 v79Var2 = v79Var;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                h8a h8aVar = this.b;
                switch (b5) {
                    case 0:
                        fg7Var.u(user.id);
                        v8a v8aVar2 = h8aVar.b;
                        new p31(v8aVar2, v8aVar2.s).e(true).j();
                        v79Var2.a(true, v8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        fg7Var.t5(null, user.id);
                        v8a v8aVar3 = h8aVar.b;
                        new p31(v8aVar3, v8aVar3.s).e(false).j();
                        v79Var2.a(true, v8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ue6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, ue6.M0(2131743553, null), new Runnable(this) { // from class: g8a
            public final /* synthetic */ h8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                v79 v79Var2 = v79Var;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                h8a h8aVar = this.b;
                switch (b52) {
                    case 0:
                        fg7Var.u(user.id);
                        v8a v8aVar2 = h8aVar.b;
                        new p31(v8aVar2, v8aVar2.s).e(true).j();
                        v79Var2.a(true, v8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        fg7Var.t5(null, user.id);
                        v8a v8aVar3 = h8aVar.b;
                        new p31(v8aVar3, v8aVar3.s).e(false).j();
                        v79Var2.a(true, v8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new jt7(this, X1, str2, v79Var, storyView, (byte) 20), ue6.M0(2131744328, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = vl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            u67 u67Var = new u67(v8aVar.w, 3, d73Var, v8aVar.getContext(), arrayList);
            u67Var.setOnClickListener(new zy4(this, arrayList, I, (byte) 21));
            I.q(u67Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            v8aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
