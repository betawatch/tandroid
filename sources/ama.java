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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ama extends no9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ ema d;

    public ama(ema emaVar) {
        this.d = emaVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ema emaVar = this.d;
        dma dmaVar = emaVar.I;
        int i = 0;
        if (emaVar.U) {
            arrayList.add(new xla(0));
            arrayList.add(new xla(6));
        } else {
            arrayList.add(new xla(0));
            if (dmaVar != null) {
                sla slaVar = dmaVar.s;
                boolean z = dmaVar.j;
                if (dmaVar.b() <= 0 && (z || (!dmaVar.e && !dmaVar.m))) {
                    if (!TextUtils.isEmpty(slaVar.c)) {
                        arrayList.add(new xla(7));
                    } else if (z) {
                        arrayList.add(new xla(5));
                    } else if (dmaVar.a <= 0) {
                        arrayList.add(new xla(5));
                    } else if (slaVar.b) {
                        arrayList.add(new xla(8));
                    } else {
                        arrayList.add(new xla(10));
                    }
                }
            }
            if (dmaVar != null) {
                ArrayList arrayList2 = dmaVar.g;
                ArrayList arrayList3 = dmaVar.i;
                if (dmaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new xla((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new xla((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (dmaVar != null) {
                if (dmaVar.e || dmaVar.m) {
                    if (dmaVar.b() <= 0) {
                        arrayList.add(new xla(6));
                    } else {
                        arrayList.add(new xla(4));
                    }
                } else if (dmaVar.k) {
                    arrayList.add(new xla(11));
                } else {
                    sla slaVar2 = dmaVar.s;
                    if (dmaVar.b() < dmaVar.a && TextUtils.isEmpty(slaVar2.c) && !slaVar2.b) {
                        arrayList.add(new xla(12));
                    }
                }
            }
        }
        arrayList.add(new xla(9));
        f();
    }

    @Override // to9
    public final int b() {
        return this.c.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((xla) this.c.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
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
        if (pp9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            xla xlaVar = (xla) arrayList.get(i);
            tk9 tk9Var = (tk9) pp9Var.a;
            TL_stories.StoryView storyView = xlaVar.b;
            TL_stories.StoryReaction storyReaction = xlaVar.c;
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
            long n = dm3.n(peer);
            ema emaVar = this.d;
            int i2 = emaVar.w;
            if (n >= 0) {
                user = kq7.w1(i2).b2(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
                j = n;
                chat = O0;
                user = null;
            }
            boolean remove = emaVar.J.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = jm9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        tk9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        tk9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        kma kmaVar = emaVar.H;
                        tk9Var.c(user2, chat, null, false, j3, kmaVar == null ? null : kmaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((xla) arrayList.get(i + 1)).a : (byte) -1;
                    tk9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    tk9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = jm9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                tk9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    kma kmaVar2 = emaVar.H;
                    tk9Var.c(user3, null, null, z, j4, kmaVar2 == null ? null : kmaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    tk9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((xla) arrayList.get(i + 1)).a : (byte) -1;
            tk9Var.a = b3 == 1 || b3 == b || b3 == 12;
            tk9Var.a(false, emaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        ema emaVar = this.d;
        int i2 = emaVar.w;
        ua3 ua3Var = emaVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new yla(this, emaVar.getContext(), b3);
                break;
            case 1:
                bj7 bj7Var = tk9.L;
                view = new zla(i2, ua3Var, this, emaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new yla(this, emaVar.getContext(), b2);
                break;
            case 3:
                view = new os4(emaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                it4 it4Var = new it4(emaVar.getContext(), ua3Var);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(28);
                it4Var.x = false;
                view = it4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                m62 m62Var = new m62(emaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, ua3Var, this, emaVar.getContext());
                x8b x8bVar = m62Var.d;
                if (i == 7) {
                    x8bVar.setVisibility(8);
                    m62Var.setSubtitle(qo6.M0(2131747736, null));
                } else if (i == 8) {
                    x8bVar.setVisibility(8);
                    m62Var.setSubtitle(qo6.M0(2131747791, null));
                } else if (i == 10) {
                    x8bVar.setVisibility(0);
                    x8bVar.setText(qo6.M0(2131745118, null));
                    m62Var.setSubtitle(qo6.M0(2131745120, null));
                } else if (emaVar.J.j) {
                    x8bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131750794, null)));
                    boolean T3 = kq7.w1(i2).T3();
                    pj6 pj6Var = m62Var.e;
                    if (!T3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) an.S2(qo6.M0(2131750793, null), -1, 0, new yja(emaVar, (byte) 3), null));
                        String M0 = qo6.M0(2131748649, null);
                        yja yjaVar = new yja(emaVar, (byte) 3);
                        ((LinearLayout.LayoutParams) pj6Var.getLayoutParams()).topMargin = an.M(12.0f);
                        TextView textView = new TextView(m62Var.getContext());
                        textView.setText(M0);
                        int i3 = ord.Bi;
                        krd krdVar = m62Var.n;
                        qsd.X(textView, i3, krdVar);
                        textView.setPadding(an.M(45.0f), an.M(12.0f), an.M(45.0f), an.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 15.0f);
                        k79 k79Var = new k79(m62Var.getContext(), (byte) 13);
                        k79Var.setOnClickListener(new nta(yjaVar, b));
                        int M = an.M(8.0f);
                        int i4 = ord.xi;
                        int u0 = ord.u0(i4, krdVar);
                        int p = gr2.p(ord.u0(i3, krdVar), 30);
                        e4a h0 = ord.h0(M, M, M, M, u0, p, p);
                        msd M2 = qsd.M(i4);
                        msd g = qsd.g(i3, 30);
                        k79Var.setBackground(h0);
                        qsd.j(k79Var, h0, M2, g, krdVar);
                        m6h.b(k79Var, 0.05f, 1.5f);
                        k79Var.addView(textView);
                        csd csdVar = m62Var.a;
                        csdVar.setClipChildren(false);
                        csdVar.addView(k79Var, tzg.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    pj6Var.setText(spannableStringBuilder);
                } else {
                    x8bVar.setVisibility(0);
                    if (emaVar.J.f) {
                        x8bVar.setText(qo6.M0(2131747744, null));
                        m62Var.setSubtitle(qo6.M0(2131747742, null));
                    } else {
                        x8bVar.setText(qo6.M0(2131747701, null));
                        m62Var.setSubtitle(qo6.M0(2131747700, null));
                    }
                }
                m62Var.e(false, false);
                view = m62Var;
                break;
            case 6:
                it4 it4Var2 = new it4(emaVar.getContext(), ua3Var);
                it4Var2.setIsSingleCell(true);
                it4Var2.setIgnoreHeightCheck(true);
                it4Var2.setItemsCount(20);
                it4Var2.setViewType(28);
                it4Var2.x = false;
                view = it4Var2;
                break;
            case 11:
            case 12:
                pj6 pj6Var2 = new pj6(emaVar.getContext(), null);
                pj6Var2.setTextSize(1, 13.0f);
                qsd.X(pj6Var2, ord.s6, ua3Var);
                qsd.G(pj6Var2, ord.D6, ua3Var);
                int M3 = an.M(16.0f);
                int M4 = an.M(21.0f);
                pj6Var2.setPadding(M4, M3, M4, M3);
                pj6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                pj6Var2.setGravity(17);
                pj6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    pj6Var2.setText(an.S2(qo6.M0(2131743896, null), -1, 0, new yja(this, (byte) 2), null));
                } else {
                    pj6Var2.setText(qo6.M0(2131745119, null));
                }
                pj6Var2.setLayoutParams(new bp9(-1, -2));
                view = pj6Var2;
                break;
        }
        return new yn9(view);
    }
}
