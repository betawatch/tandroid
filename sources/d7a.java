// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class d7a implements ha9 {
    public final /* synthetic */ jgb a;
    public final /* synthetic */ r7a b;

    public d7a(r7a r7aVar, jgb jgbVar) {
        this.b = r7aVar;
        this.a = jgbVar;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ef7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        r7a r7aVar = this.b;
        j63 j63Var = r7aVar.s;
        int i2 = r7aVar.w;
        if (!(view instanceof s69)) {
            return false;
        }
        final s69 s69Var = (s69) view;
        jgb jgbVar = this.a;
        if (jgbVar.w == null || (storyView = ((k7a) r7aVar.x.c.get(i)).b) == null || (X1 = (s1 = ef7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || wv2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = r7aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = jfc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        jw5 I = jw5.I(jgbVar.w, j63Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(xrb.v0(xrb.h5, j63Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, xd6.a0(null, null, 2131744308, str), new Runnable(this) { // from class: b7a
            public final /* synthetic */ d7a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                s69 s69Var2 = s69Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ef7 ef7Var = s1;
                d7a d7aVar = this.b;
                switch (b3) {
                    case 0:
                        ef7Var.O1().m0(user.id, true, true);
                        r7a r7aVar2 = d7aVar.b;
                        new e31(r7aVar2, r7aVar2.s).Q(R.raw.ic_ban, 36, xd6.a0(null, null, 2131744309, str3)).j();
                        s69Var2.a(true, r7aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ef7Var.O1().m0(user.id, false, true);
                        r7a r7aVar3 = d7aVar.b;
                        new e31(r7aVar3, r7aVar3.s).Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131744107, str3)).j();
                        s69Var2.a(true, r7aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, xd6.a0(null, null, 2131744108, str2), new Runnable(this) { // from class: b7a
            public final /* synthetic */ d7a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                s69 s69Var2 = s69Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ef7 ef7Var = s1;
                d7a d7aVar = this.b;
                switch (b32) {
                    case 0:
                        ef7Var.O1().m0(user.id, true, true);
                        r7a r7aVar2 = d7aVar.b;
                        new e31(r7aVar2, r7aVar2.s).Q(R.raw.ic_ban, 36, xd6.a0(null, null, 2131744309, str3)).j();
                        s69Var2.a(true, r7aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ef7Var.O1().m0(user.id, false, true);
                        r7a r7aVar3 = d7aVar.b;
                        new e31(r7aVar3, r7aVar3.s).Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131744107, str3)).j();
                        s69Var2.a(true, r7aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: c7a
            public final /* synthetic */ d7a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                s69 s69Var2 = s69Var;
                TLRPC.User user = X1;
                ef7 ef7Var = s1;
                d7a d7aVar = this.b;
                switch (b5) {
                    case 0:
                        ef7Var.u(user.id);
                        r7a r7aVar2 = d7aVar.b;
                        new e31(r7aVar2, r7aVar2.s).e(true).j();
                        s69Var2.a(true, r7aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ef7Var.O1().m0(user.id, false, true);
                        ef7Var.t5(null, user.id);
                        r7a r7aVar3 = d7aVar.b;
                        new e31(r7aVar3, r7aVar3.s).e(false).j();
                        s69Var2.a(true, r7aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, xd6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, xd6.M0(2131743558, null), new Runnable(this) { // from class: c7a
            public final /* synthetic */ d7a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                s69 s69Var2 = s69Var;
                TLRPC.User user = X1;
                ef7 ef7Var = s1;
                d7a d7aVar = this.b;
                switch (b52) {
                    case 0:
                        ef7Var.u(user.id);
                        r7a r7aVar2 = d7aVar.b;
                        new e31(r7aVar2, r7aVar2.s).e(true).j();
                        s69Var2.a(true, r7aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ef7Var.O1().m0(user.id, false, true);
                        ef7Var.t5(null, user.id);
                        r7a r7aVar3 = d7aVar.b;
                        new e31(r7aVar3, r7aVar3.s).e(false).j();
                        s69Var2.a(true, r7aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new fs7(this, X1, str2, s69Var, storyView, (byte) 20), xd6.M0(2131744333, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = wl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            w57 w57Var = new w57(r7aVar.w, 3, j63Var, r7aVar.getContext(), arrayList);
            w57Var.setOnClickListener(new dy4(this, arrayList, I, (byte) 21));
            I.q(w57Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            r7aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
