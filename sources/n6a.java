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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n6a extends t99 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ r6a d;

    public n6a(r6a r6aVar) {
        this.d = r6aVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        r6a r6aVar = this.d;
        q6a q6aVar = r6aVar.F;
        int i = 0;
        if (r6aVar.R) {
            arrayList.add(new k6a(0));
            arrayList.add(new k6a(6));
        } else {
            arrayList.add(new k6a(0));
            if (q6aVar != null) {
                f6a f6aVar = q6aVar.s;
                boolean z = q6aVar.j;
                if (q6aVar.b() <= 0 && (z || (!q6aVar.e && !q6aVar.m))) {
                    if (!TextUtils.isEmpty(f6aVar.c)) {
                        arrayList.add(new k6a(7));
                    } else if (z) {
                        arrayList.add(new k6a(5));
                    } else if (q6aVar.a <= 0) {
                        arrayList.add(new k6a(5));
                    } else if (f6aVar.b) {
                        arrayList.add(new k6a(8));
                    } else {
                        arrayList.add(new k6a(10));
                    }
                }
            }
            if (q6aVar != null) {
                ArrayList arrayList2 = q6aVar.g;
                ArrayList arrayList3 = q6aVar.i;
                if (q6aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new k6a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new k6a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (q6aVar != null) {
                if (q6aVar.e || q6aVar.m) {
                    if (q6aVar.b() <= 0) {
                        arrayList.add(new k6a(6));
                    } else {
                        arrayList.add(new k6a(4));
                    }
                } else if (q6aVar.k) {
                    arrayList.add(new k6a(11));
                } else {
                    f6a f6aVar2 = q6aVar.s;
                    if (q6aVar.b() < q6aVar.a && TextUtils.isEmpty(f6aVar2.c) && !f6aVar2.b) {
                        arrayList.add(new k6a(12));
                    }
                }
            }
        }
        arrayList.add(new k6a(9));
        f();
    }

    @Override // aa9
    public final int b() {
        return this.c.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((k6a) this.c.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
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
        if (xa9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            k6a k6aVar = (k6a) arrayList.get(i);
            t59 t59Var = (t59) xa9Var.a;
            TL_stories.StoryView storyView = k6aVar.b;
            TL_stories.StoryReaction storyReaction = k6aVar.c;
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
            long n = fh3.n(peer);
            r6a r6aVar = this.d;
            int i2 = r6aVar.w;
            if (n >= 0) {
                user = ye7.t1(i2).Y1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-n));
                j = n;
                chat = N0;
                user = null;
            }
            boolean remove = r6aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = l79.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        t59Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        t59Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        x6a x6aVar = r6aVar.E;
                        t59Var.c(user2, chat, null, false, j3, x6aVar == null ? null : x6aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((k6a) arrayList.get(i + 1)).a : (byte) -1;
                    t59Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    t59Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = l79.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                t59Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    x6a x6aVar2 = r6aVar.E;
                    t59Var.c(user3, null, null, z, j4, x6aVar2 == null ? null : x6aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    t59Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((k6a) arrayList.get(i + 1)).a : (byte) -1;
            t59Var.a = b3 == 1 || b3 == b || b3 == 12;
            t59Var.a(false, r6aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        r6a r6aVar = this.d;
        int i2 = r6aVar.w;
        f73 f73Var = r6aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new l6a(this, r6aVar.getContext(), b2);
                break;
            case 1:
                x77 x77Var = t59.I;
                view = new m6a(i2, f73Var, this, r6aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new l6a(this, r6aVar.getContext(), b);
                break;
            case 3:
                view = new el4(r6aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                xl4 xl4Var = new xl4(r6aVar.getContext(), f73Var);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(28);
                xl4Var.x = false;
                view = xl4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                i42 i42Var = new i42(r6aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, f73Var, this, r6aVar.getContext());
                osa osaVar = i42Var.d;
                if (i == 7) {
                    osaVar.setVisibility(8);
                    i42Var.setSubtitle(nd6.M0(2131747866, null));
                } else if (i == 8) {
                    osaVar.setVisibility(8);
                    i42Var.setSubtitle(nd6.M0(2131747921, null));
                } else if (i == 10) {
                    osaVar.setVisibility(0);
                    osaVar.setText(nd6.M0(2131745258, null));
                    i42Var.setSubtitle(nd6.M0(2131745260, null));
                } else if (r6aVar.G.j) {
                    osaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) hm.S2(nd6.M0(2131750804, null)));
                    boolean N3 = ye7.t1(i2).N3();
                    n86 n86Var = i42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) hm.N2(nd6.M0(2131750803, null), -1, 0, new xy9(r6aVar, (byte) 13), null));
                        String M0 = nd6.M0(2131748732, null);
                        xy9 xy9Var = new xy9(r6aVar, (byte) 13);
                        ((LinearLayout.LayoutParams) n86Var.getLayoutParams()).topMargin = hm.L(12.0f);
                        TextView textView = new TextView(i42Var.getContext());
                        textView.setText(M0);
                        int i3 = brb.Ji;
                        wqb wqbVar = i42Var.n;
                        asb.X(textView, i3, wqbVar);
                        textView.setPadding(hm.L(45.0f), hm.L(12.0f), hm.L(45.0f), hm.L(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(hm.o());
                        textView.setTextSize(1, 15.0f);
                        xt8 xt8Var = new xt8(i42Var.getContext(), (byte) 13);
                        xt8Var.setOnClickListener(new ama(xy9Var, (byte) 11));
                        int L = hm.L(8.0f);
                        int i4 = brb.Fi;
                        int v0 = brb.v0(i4, wqbVar);
                        int p = co2.p(brb.v0(i3, wqbVar), 30);
                        hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
                        wrb M = asb.M(i4);
                        wrb g = asb.g(i3, 30);
                        xt8Var.setBackground(i0);
                        asb.j(xt8Var, i0, M, g, wqbVar);
                        s1f.b(xt8Var, 0.05f, 1.5f);
                        xt8Var.addView(textView);
                        qrb qrbVar = i42Var.a;
                        qrbVar.setClipChildren(false);
                        qrbVar.addView(xt8Var, dve.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    n86Var.setText(spannableStringBuilder);
                } else {
                    osaVar.setVisibility(0);
                    if (r6aVar.G.f) {
                        osaVar.setText(nd6.M0(2131747874, null));
                        i42Var.setSubtitle(nd6.M0(2131747872, null));
                    } else {
                        osaVar.setText(nd6.M0(2131747831, null));
                        i42Var.setSubtitle(nd6.M0(2131747830, null));
                    }
                }
                i42Var.e(false, false);
                view = i42Var;
                break;
            case 6:
                xl4 xl4Var2 = new xl4(r6aVar.getContext(), f73Var);
                xl4Var2.setIsSingleCell(true);
                xl4Var2.setIgnoreHeightCheck(true);
                xl4Var2.setItemsCount(20);
                xl4Var2.setViewType(28);
                xl4Var2.x = false;
                view = xl4Var2;
                break;
            case 11:
            case 12:
                n86 n86Var2 = new n86(r6aVar.getContext(), null);
                n86Var2.setTextSize(1, 13.0f);
                asb.X(n86Var2, brb.y6, f73Var);
                asb.G(n86Var2, brb.J6, f73Var);
                int L2 = hm.L(16.0f);
                int L3 = hm.L(21.0f);
                n86Var2.setPadding(L3, L2, L3, L2);
                n86Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                n86Var2.setGravity(17);
                n86Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    n86Var2.setText(hm.N2(nd6.M0(2131744068, null), -1, 0, new xy9(this, (byte) 12), null));
                } else {
                    n86Var2.setText(nd6.M0(2131745259, null));
                }
                n86Var2.setLayoutParams(new ja9(-1, -2));
                view = n86Var2;
                break;
        }
        return new e99(view);
    }
}
