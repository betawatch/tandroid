// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class g8a implements jb9 {
    public final /* synthetic */ nhb a;
    public final /* synthetic */ u8a b;

    public g8a(u8a u8aVar, nhb nhbVar) {
        this.b = u8aVar;
        this.a = nhbVar;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final fg7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        u8a u8aVar = this.b;
        d73 d73Var = u8aVar.s;
        int i2 = u8aVar.w;
        if (!(view instanceof u79)) {
            return false;
        }
        final u79 u79Var = (u79) view;
        nhb nhbVar = this.a;
        if (nhbVar.w == null || (storyView = ((n8a) u8aVar.x.c.get(i)).b) == null || (X1 = (s1 = fg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || pw2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = u8aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = ogc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        ix5 I = ix5.I(nhbVar.w, d73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(ctb.v0(ctb.h5, d73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ve6.a0(null, null, 2131744308, str), new Runnable(this) { // from class: e8a
            public final /* synthetic */ g8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                u79 u79Var2 = u79Var;
                String str3 = str2;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                g8a g8aVar = this.b;
                switch (b3) {
                    case 0:
                        fg7Var.O1().m0(user.id, true, true);
                        u8a u8aVar2 = g8aVar.b;
                        new p31(u8aVar2, u8aVar2.s).Q(R.raw.ic_ban, 36, ve6.a0(null, null, 2131744309, str3)).j();
                        u79Var2.a(true, u8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        u8a u8aVar3 = g8aVar.b;
                        new p31(u8aVar3, u8aVar3.s).Q(R.raw.contact_check, 36, ve6.a0(null, null, 2131744107, str3)).j();
                        u79Var2.a(true, u8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, ve6.a0(null, null, 2131744108, str2), new Runnable(this) { // from class: e8a
            public final /* synthetic */ g8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                u79 u79Var2 = u79Var;
                String str3 = str2;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                g8a g8aVar = this.b;
                switch (b32) {
                    case 0:
                        fg7Var.O1().m0(user.id, true, true);
                        u8a u8aVar2 = g8aVar.b;
                        new p31(u8aVar2, u8aVar2.s).Q(R.raw.ic_ban, 36, ve6.a0(null, null, 2131744309, str3)).j();
                        u79Var2.a(true, u8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        u8a u8aVar3 = g8aVar.b;
                        new p31(u8aVar3, u8aVar3.s).Q(R.raw.contact_check, 36, ve6.a0(null, null, 2131744107, str3)).j();
                        u79Var2.a(true, u8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: f8a
            public final /* synthetic */ g8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                u79 u79Var2 = u79Var;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                g8a g8aVar = this.b;
                switch (b5) {
                    case 0:
                        fg7Var.u(user.id);
                        u8a u8aVar2 = g8aVar.b;
                        new p31(u8aVar2, u8aVar2.s).e(true).j();
                        u79Var2.a(true, u8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        fg7Var.t5(null, user.id);
                        u8a u8aVar3 = g8aVar.b;
                        new p31(u8aVar3, u8aVar3.s).e(false).j();
                        u79Var2.a(true, u8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ve6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, ve6.M0(2131743558, null), new Runnable(this) { // from class: f8a
            public final /* synthetic */ g8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                u79 u79Var2 = u79Var;
                TLRPC.User user = X1;
                fg7 fg7Var = s1;
                g8a g8aVar = this.b;
                switch (b52) {
                    case 0:
                        fg7Var.u(user.id);
                        u8a u8aVar2 = g8aVar.b;
                        new p31(u8aVar2, u8aVar2.s).e(true).j();
                        u79Var2.a(true, u8aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        fg7Var.O1().m0(user.id, false, true);
                        fg7Var.t5(null, user.id);
                        u8a u8aVar3 = g8aVar.b;
                        new p31(u8aVar3, u8aVar3.s).e(false).j();
                        u79Var2.a(true, u8aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new it7(this, X1, str2, u79Var, storyView, (byte) 20), ve6.M0(2131744333, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = vl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            v67 v67Var = new v67(u8aVar.w, 3, d73Var, u8aVar.getContext(), arrayList);
            v67Var.setOnClickListener(new az4(this, arrayList, I, (byte) 21));
            I.q(v67Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            u8aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
