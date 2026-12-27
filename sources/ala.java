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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ala extends on9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ ela d;

    public ala(ela elaVar) {
        this.d = elaVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ela elaVar = this.d;
        dla dlaVar = elaVar.I;
        int i = 0;
        if (elaVar.U) {
            arrayList.add(new xka(0));
            arrayList.add(new xka(6));
        } else {
            arrayList.add(new xka(0));
            if (dlaVar != null) {
                ska skaVar = dlaVar.s;
                boolean z = dlaVar.j;
                if (dlaVar.b() <= 0 && (z || (!dlaVar.e && !dlaVar.m))) {
                    if (!TextUtils.isEmpty(skaVar.c)) {
                        arrayList.add(new xka(7));
                    } else if (z) {
                        arrayList.add(new xka(5));
                    } else if (dlaVar.a <= 0) {
                        arrayList.add(new xka(5));
                    } else if (skaVar.b) {
                        arrayList.add(new xka(8));
                    } else {
                        arrayList.add(new xka(10));
                    }
                }
            }
            if (dlaVar != null) {
                ArrayList arrayList2 = dlaVar.g;
                ArrayList arrayList3 = dlaVar.i;
                if (dlaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new xka((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new xka((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (dlaVar != null) {
                if (dlaVar.e || dlaVar.m) {
                    if (dlaVar.b() <= 0) {
                        arrayList.add(new xka(6));
                    } else {
                        arrayList.add(new xka(4));
                    }
                } else if (dlaVar.k) {
                    arrayList.add(new xka(11));
                } else {
                    ska skaVar2 = dlaVar.s;
                    if (dlaVar.b() < dlaVar.a && TextUtils.isEmpty(skaVar2.c) && !skaVar2.b) {
                        arrayList.add(new xka(12));
                    }
                }
            }
        }
        arrayList.add(new xka(9));
        f();
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((xka) this.c.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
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
        if (qo9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            xka xkaVar = (xka) arrayList.get(i);
            tj9 tj9Var = (tj9) qo9Var.a;
            TL_stories.StoryView storyView = xkaVar.b;
            TL_stories.StoryReaction storyReaction = xkaVar.c;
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
            long n = cm3.n(peer);
            ela elaVar = this.d;
            int i2 = elaVar.w;
            if (n >= 0) {
                user = wp7.w1(i2).b2(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-n));
                j = n;
                chat = O0;
                user = null;
            }
            boolean remove = elaVar.J.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = kl9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        tj9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        tj9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        kla klaVar = elaVar.H;
                        tj9Var.c(user2, chat, null, false, j3, klaVar == null ? null : klaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((xka) arrayList.get(i + 1)).a : (byte) -1;
                    tj9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    tj9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = kl9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                tj9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    kla klaVar2 = elaVar.H;
                    tj9Var.c(user3, null, null, z, j4, klaVar2 == null ? null : klaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    tj9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((xka) arrayList.get(i + 1)).a : (byte) -1;
            tj9Var.a = b3 == 1 || b3 == b || b3 == 12;
            tj9Var.a(false, elaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        ela elaVar = this.d;
        int i2 = elaVar.w;
        ta3 ta3Var = elaVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new yka(this, elaVar.getContext(), b3);
                break;
            case 1:
                ni7 ni7Var = tj9.L;
                view = new zka(i2, ta3Var, this, elaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new yka(this, elaVar.getContext(), b2);
                break;
            case 3:
                view = new ns4(elaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ht4 ht4Var = new ht4(elaVar.getContext(), ta3Var);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(28);
                ht4Var.x = false;
                view = ht4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                l62 l62Var = new l62(elaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, ta3Var, this, elaVar.getContext());
                y7b y7bVar = l62Var.d;
                if (i == 7) {
                    y7bVar.setVisibility(8);
                    l62Var.setSubtitle(oo6.M0(2131747736, null));
                } else if (i == 8) {
                    y7bVar.setVisibility(8);
                    l62Var.setSubtitle(oo6.M0(2131747791, null));
                } else if (i == 10) {
                    y7bVar.setVisibility(0);
                    y7bVar.setText(oo6.M0(2131745118, null));
                    l62Var.setSubtitle(oo6.M0(2131745120, null));
                } else if (elaVar.J.j) {
                    y7bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) an.X2(oo6.M0(2131750794, null)));
                    boolean T3 = wp7.w1(i2).T3();
                    nj6 nj6Var = l62Var.e;
                    if (!T3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) an.S2(oo6.M0(2131750793, null), -1, 0, new xia(elaVar, (byte) 3), null));
                        String M0 = oo6.M0(2131748649, null);
                        xia xiaVar = new xia(elaVar, (byte) 3);
                        ((LinearLayout.LayoutParams) nj6Var.getLayoutParams()).topMargin = an.M(12.0f);
                        TextView textView = new TextView(l62Var.getContext());
                        textView.setText(M0);
                        int i3 = fqd.Bi;
                        bqd bqdVar = l62Var.n;
                        hrd.X(textView, i3, bqdVar);
                        textView.setPadding(an.M(45.0f), an.M(12.0f), an.M(45.0f), an.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 15.0f);
                        l69 l69Var = new l69(l62Var.getContext(), (byte) 13);
                        l69Var.setOnClickListener(new nsa(xiaVar, b));
                        int M = an.M(8.0f);
                        int i4 = fqd.xi;
                        int u0 = fqd.u0(i4, bqdVar);
                        int p = fr2.p(fqd.u0(i3, bqdVar), 30);
                        f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
                        drd M2 = hrd.M(i4);
                        drd g = hrd.g(i3, 30);
                        l69Var.setBackground(h0);
                        hrd.j(l69Var, h0, M2, g, bqdVar);
                        y4h.b(l69Var, 0.05f, 1.5f);
                        l69Var.addView(textView);
                        tqd tqdVar = l62Var.a;
                        tqdVar.setClipChildren(false);
                        tqdVar.addView(l69Var, hyg.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    nj6Var.setText(spannableStringBuilder);
                } else {
                    y7bVar.setVisibility(0);
                    if (elaVar.J.f) {
                        y7bVar.setText(oo6.M0(2131747744, null));
                        l62Var.setSubtitle(oo6.M0(2131747742, null));
                    } else {
                        y7bVar.setText(oo6.M0(2131747701, null));
                        l62Var.setSubtitle(oo6.M0(2131747700, null));
                    }
                }
                l62Var.e(false, false);
                view = l62Var;
                break;
            case 6:
                ht4 ht4Var2 = new ht4(elaVar.getContext(), ta3Var);
                ht4Var2.setIsSingleCell(true);
                ht4Var2.setIgnoreHeightCheck(true);
                ht4Var2.setItemsCount(20);
                ht4Var2.setViewType(28);
                ht4Var2.x = false;
                view = ht4Var2;
                break;
            case 11:
            case 12:
                nj6 nj6Var2 = new nj6(elaVar.getContext(), null);
                nj6Var2.setTextSize(1, 13.0f);
                hrd.X(nj6Var2, fqd.s6, ta3Var);
                hrd.G(nj6Var2, fqd.D6, ta3Var);
                int M3 = an.M(16.0f);
                int M4 = an.M(21.0f);
                nj6Var2.setPadding(M4, M3, M4, M3);
                nj6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                nj6Var2.setGravity(17);
                nj6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    nj6Var2.setText(an.S2(oo6.M0(2131743896, null), -1, 0, new xia(this, (byte) 2), null));
                } else {
                    nj6Var2.setText(oo6.M0(2131745119, null));
                }
                nj6Var2.setLayoutParams(new co9(-1, -2));
                view = nj6Var2;
                break;
        }
        return new zm9(view);
    }
}
