// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class n7a extends qa9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ r7a d;

    public n7a(r7a r7aVar) {
        this.d = r7aVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        r7a r7aVar = this.d;
        q7a q7aVar = r7aVar.F;
        int i = 0;
        if (r7aVar.R) {
            arrayList.add(new k7a(0));
            arrayList.add(new k7a(6));
        } else {
            arrayList.add(new k7a(0));
            if (q7aVar != null) {
                f7a f7aVar = q7aVar.s;
                boolean z = q7aVar.j;
                if (q7aVar.b() <= 0 && (z || (!q7aVar.e && !q7aVar.m))) {
                    if (!TextUtils.isEmpty(f7aVar.c)) {
                        arrayList.add(new k7a(7));
                    } else if (z) {
                        arrayList.add(new k7a(5));
                    } else if (q7aVar.a <= 0) {
                        arrayList.add(new k7a(5));
                    } else if (f7aVar.b) {
                        arrayList.add(new k7a(8));
                    } else {
                        arrayList.add(new k7a(10));
                    }
                }
            }
            if (q7aVar != null) {
                ArrayList arrayList2 = q7aVar.g;
                ArrayList arrayList3 = q7aVar.i;
                if (q7aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new k7a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new k7a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (q7aVar != null) {
                if (q7aVar.e || q7aVar.m) {
                    if (q7aVar.b() <= 0) {
                        arrayList.add(new k7a(6));
                    } else {
                        arrayList.add(new k7a(4));
                    }
                } else if (q7aVar.k) {
                    arrayList.add(new k7a(11));
                } else {
                    f7a f7aVar2 = q7aVar.s;
                    if (q7aVar.b() < q7aVar.a && TextUtils.isEmpty(f7aVar2.c) && !f7aVar2.b) {
                        arrayList.add(new k7a(12));
                    }
                }
            }
        }
        arrayList.add(new k7a(9));
        f();
    }

    @Override // xa9
    public final int b() {
        return this.c.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((k7a) this.c.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (ub9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            k7a k7aVar = (k7a) arrayList.get(i);
            s69 s69Var = (s69) ub9Var.a;
            TL_stories.StoryView storyView = k7aVar.b;
            TL_stories.StoryReaction storyReaction = k7aVar.c;
            if (storyView != null) {
                if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                    peer = storyView.peer_id;
                } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward) || (message2 = storyView.message) == null) {
                    peer = new TLRPC.TL_peerUser();
                    peer.user_id = storyView.user_id;
                } else {
                    peer = message2.peer_id;
                }
            } else if (storyReaction != null) {
                peer = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    peer = message.peer_id;
                }
            } else {
                peer = null;
            }
            long n = ig3.n(peer);
            r7a r7aVar = this.d;
            int i2 = r7aVar.w;
            if (n >= 0) {
                user = ef7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = r7aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = k89.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        s69Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        s69Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        x7a x7aVar = r7aVar.E;
                        s69Var.c(user2, chat, null, false, j3, x7aVar == null ? null : x7aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((k7a) arrayList.get(i + 1)).a : (byte) -1;
                    s69Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    s69Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = k89.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                s69Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    x7a x7aVar2 = r7aVar.E;
                    s69Var.c(user3, null, null, z, j4, x7aVar2 == null ? null : x7aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    s69Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((k7a) arrayList.get(i + 1)).a : (byte) -1;
            s69Var.a = b3 == 1 || b3 == b || b3 == 12;
            s69Var.a(false, r7aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        r7a r7aVar = this.d;
        int i2 = r7aVar.w;
        j63 j63Var = r7aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new l7a(this, r7aVar.getContext(), b2);
                break;
            case 1:
                f87 f87Var = s69.I;
                view = new m7a(i2, j63Var, this, r7aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new l7a(this, r7aVar.getContext(), b);
                break;
            case 3:
                view = new bl4(r7aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ul4 ul4Var = new ul4(r7aVar.getContext(), j63Var);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(28);
                ul4Var.x = false;
                view = ul4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                m32 m32Var = new m32(r7aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, j63Var, this, r7aVar.getContext());
                nta ntaVar = m32Var.d;
                if (i == 7) {
                    ntaVar.setVisibility(8);
                    m32Var.setSubtitle(xd6.M0(2131747890, null));
                } else if (i == 8) {
                    ntaVar.setVisibility(8);
                    m32Var.setSubtitle(xd6.M0(2131747945, null));
                } else if (i == 10) {
                    ntaVar.setVisibility(0);
                    ntaVar.setText(xd6.M0(2131745282, null));
                    m32Var.setSubtitle(xd6.M0(2131745284, null));
                } else if (r7aVar.G.j) {
                    ntaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) hl.T2(xd6.M0(2131750828, null)));
                    boolean M3 = ef7.s1(i2).M3();
                    v86 v86Var = m32Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) hl.O2(xd6.M0(2131750827, null), -1, 0, new q0a(r7aVar, (byte) 12), null));
                        String M0 = xd6.M0(2131748756, null);
                        q0a q0aVar = new q0a(r7aVar, (byte) 12);
                        ((LinearLayout.LayoutParams) v86Var.getLayoutParams()).topMargin = hl.M(12.0f);
                        TextView textView = new TextView(m32Var.getContext());
                        textView.setText(M0);
                        int i3 = xrb.Ji;
                        trb trbVar = m32Var.n;
                        vsb.X(textView, i3, trbVar);
                        textView.setPadding(hl.M(45.0f), hl.M(12.0f), hl.M(45.0f), hl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(hl.o());
                        textView.setTextSize(1, 15.0f);
                        xu8 xu8Var = new xu8(m32Var.getContext(), (byte) 13);
                        xu8Var.setOnClickListener(new iwa(q0aVar, b3));
                        int M = hl.M(8.0f);
                        int i4 = xrb.Fi;
                        int v0 = xrb.v0(i4, trbVar);
                        int o = fn2.o(xrb.v0(i3, trbVar), 30);
                        hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
                        rsb M2 = vsb.M(i4);
                        rsb g = vsb.g(i3, 30);
                        xu8Var.setBackground(i0);
                        vsb.j(xu8Var, i0, M2, g, trbVar);
                        c3f.b(xu8Var, 0.05f, 1.5f);
                        xu8Var.addView(textView);
                        lsb lsbVar = m32Var.a;
                        lsbVar.setClipChildren(false);
                        lsbVar.addView(xu8Var, rwe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    v86Var.setText(spannableStringBuilder);
                } else {
                    ntaVar.setVisibility(0);
                    if (r7aVar.G.f) {
                        ntaVar.setText(xd6.M0(2131747898, null));
                        m32Var.setSubtitle(xd6.M0(2131747896, null));
                    } else {
                        ntaVar.setText(xd6.M0(2131747855, null));
                        m32Var.setSubtitle(xd6.M0(2131747854, null));
                    }
                }
                m32Var.e(false, false);
                view = m32Var;
                break;
            case 6:
                ul4 ul4Var2 = new ul4(r7aVar.getContext(), j63Var);
                ul4Var2.setIsSingleCell(true);
                ul4Var2.setIgnoreHeightCheck(true);
                ul4Var2.setItemsCount(20);
                ul4Var2.setViewType(28);
                ul4Var2.x = false;
                view = ul4Var2;
                break;
            case 11:
            case 12:
                v86 v86Var2 = new v86(r7aVar.getContext(), null);
                v86Var2.setTextSize(1, 13.0f);
                vsb.X(v86Var2, xrb.y6, j63Var);
                vsb.G(v86Var2, xrb.J6, j63Var);
                int M4 = hl.M(16.0f);
                int M5 = hl.M(21.0f);
                v86Var2.setPadding(M5, M4, M5, M4);
                v86Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                v86Var2.setGravity(17);
                v86Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    v86Var2.setText(hl.O2(xd6.M0(2131744092, null), -1, 0, new q0a(this, (byte) 11), null));
                } else {
                    v86Var2.setText(xd6.M0(2131745283, null));
                }
                v86Var2.setLayoutParams(new gb9(-1, -2));
                view = v86Var2;
                break;
        }
        return new ba9(view);
    }
}
