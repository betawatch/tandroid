// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qka implements fn9 {
    public final /* synthetic */ gvb a;
    public final /* synthetic */ ela b;

    public qka(ela elaVar, gvb gvbVar) {
        this.b = elaVar;
        this.a = gvbVar;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final wp7 w1;
        final TLRPC.User b2;
        boolean z;
        TLRPC.InputStickerSet c;
        ela elaVar = this.b;
        ta3 ta3Var = elaVar.s;
        int i2 = elaVar.w;
        if (!(view instanceof tj9)) {
            return false;
        }
        final tj9 tj9Var = (tj9) view;
        gvb gvbVar = this.a;
        if (gvbVar.w == null || (storyView = ((xka) elaVar.x.c.get(i)).b) == null || (b2 = (w1 = wp7.w1(i2)).b2(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || a03.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = elaVar.b(storyView);
        boolean M = w1.S1().M(storyView);
        boolean D = nee.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        w66 I = w66.I(gvbVar.w, ta3Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(fqd.u0(fqd.b5, ta3Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, oo6.a0(null, null, 2131744112, str), new Runnable(this) { // from class: oka
            public final /* synthetic */ qka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                TL_stories.StoryView storyView2 = storyView;
                tj9 tj9Var2 = tj9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                wp7 wp7Var = w1;
                qka qkaVar = this.b;
                switch (b4) {
                    case 0:
                        wp7Var.S1().m0(user.id, true, true);
                        ela elaVar2 = qkaVar.b;
                        new w51(elaVar2, elaVar2.s).Q(R.raw.ic_ban, 36, oo6.a0(null, null, 2131744113, str3)).j();
                        tj9Var2.a(true, elaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        wp7Var.S1().m0(user.id, false, true);
                        ela elaVar3 = qkaVar.b;
                        new w51(elaVar3, elaVar3.s).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131743911, str3)).j();
                        tj9Var2.a(true, elaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, oo6.a0(null, null, 2131743912, str2), new Runnable(this) { // from class: oka
            public final /* synthetic */ qka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                TL_stories.StoryView storyView2 = storyView;
                tj9 tj9Var2 = tj9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                wp7 wp7Var = w1;
                qka qkaVar = this.b;
                switch (b42) {
                    case 0:
                        wp7Var.S1().m0(user.id, true, true);
                        ela elaVar2 = qkaVar.b;
                        new w51(elaVar2, elaVar2.s).Q(R.raw.ic_ban, 36, oo6.a0(null, null, 2131744113, str3)).j();
                        tj9Var2.a(true, elaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        wp7Var.S1().m0(user.id, false, true);
                        ela elaVar3 = qkaVar.b;
                        new w51(elaVar3, elaVar3.s).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131743911, str3)).j();
                        tj9Var2.a(true, elaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: pka
            public final /* synthetic */ qka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                TL_stories.StoryView storyView2 = storyView;
                tj9 tj9Var2 = tj9Var;
                TLRPC.User user = b2;
                wp7 wp7Var = w1;
                qka qkaVar = this.b;
                switch (b6) {
                    case 0:
                        wp7Var.u(user.id);
                        ela elaVar2 = qkaVar.b;
                        new w51(elaVar2, elaVar2.s).e(true).j();
                        tj9Var2.a(true, elaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        wp7Var.S1().m0(user.id, false, true);
                        wp7Var.A5(null, user.id);
                        ela elaVar3 = qkaVar.b;
                        new w51(elaVar3, elaVar3.s).e(false).j();
                        tj9Var2.a(true, elaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, oo6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, oo6.M0(2131743360, null), new Runnable(this) { // from class: pka
            public final /* synthetic */ qka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                TL_stories.StoryView storyView2 = storyView;
                tj9 tj9Var2 = tj9Var;
                TLRPC.User user = b2;
                wp7 wp7Var = w1;
                qka qkaVar = this.b;
                switch (b62) {
                    case 0:
                        wp7Var.u(user.id);
                        ela elaVar2 = qkaVar.b;
                        new w51(elaVar2, elaVar2.s).e(true).j();
                        tj9Var2.a(true, elaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        wp7Var.S1().m0(user.id, false, true);
                        wp7Var.A5(null, user.id);
                        ela elaVar3 = qkaVar.b;
                        new w51(elaVar3, elaVar3.s).e(false).j();
                        tj9Var2.a(true, elaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new cs7(this, b2, str2, tj9Var, storyView, (byte) 22), oo6.M0(2131744137, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = pn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            dg7 dg7Var = new dg7(elaVar.w, 3, ta3Var, elaVar.getContext(), arrayList);
            dg7Var.setOnClickListener(new k75(this, arrayList, I, (byte) 21));
            I.q(dg7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            elaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
