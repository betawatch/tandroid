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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class f9a extends kc9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ j9a d;

    public f9a(j9a j9aVar) {
        this.d = j9aVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        j9a j9aVar = this.d;
        i9a i9aVar = j9aVar.F;
        int i = 0;
        if (j9aVar.R) {
            arrayList.add(new c9a(0));
            arrayList.add(new c9a(6));
        } else {
            arrayList.add(new c9a(0));
            if (i9aVar != null) {
                x8a x8aVar = i9aVar.s;
                boolean z = i9aVar.j;
                if (i9aVar.b() <= 0 && (z || (!i9aVar.e && !i9aVar.m))) {
                    if (!TextUtils.isEmpty(x8aVar.c)) {
                        arrayList.add(new c9a(7));
                    } else if (z) {
                        arrayList.add(new c9a(5));
                    } else if (i9aVar.a <= 0) {
                        arrayList.add(new c9a(5));
                    } else if (x8aVar.b) {
                        arrayList.add(new c9a(8));
                    } else {
                        arrayList.add(new c9a(10));
                    }
                }
            }
            if (i9aVar != null) {
                ArrayList arrayList2 = i9aVar.g;
                ArrayList arrayList3 = i9aVar.i;
                if (i9aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new c9a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new c9a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (i9aVar != null) {
                if (i9aVar.e || i9aVar.m) {
                    if (i9aVar.b() <= 0) {
                        arrayList.add(new c9a(6));
                    } else {
                        arrayList.add(new c9a(4));
                    }
                } else if (i9aVar.k) {
                    arrayList.add(new c9a(11));
                } else {
                    x8a x8aVar2 = i9aVar.s;
                    if (i9aVar.b() < i9aVar.a && TextUtils.isEmpty(x8aVar2.c) && !x8aVar2.b) {
                        arrayList.add(new c9a(12));
                    }
                }
            }
        }
        arrayList.add(new c9a(9));
        f();
    }

    @Override // rc9
    public final int b() {
        return this.c.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((c9a) this.c.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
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
        if (od9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            c9a c9aVar = (c9a) arrayList.get(i);
            m89 m89Var = (m89) od9Var.a;
            TL_stories.StoryView storyView = c9aVar.b;
            TL_stories.StoryReaction storyReaction = c9aVar.c;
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
            long n = uh3.n(peer);
            j9a j9aVar = this.d;
            int i2 = j9aVar.w;
            if (n >= 0) {
                user = yg7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = j9aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = ea9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        m89Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        m89Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        p9a p9aVar = j9aVar.E;
                        m89Var.c(user2, chat, null, false, j3, p9aVar == null ? null : p9aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((c9a) arrayList.get(i + 1)).a : (byte) -1;
                    m89Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    m89Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = ea9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                m89Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    p9a p9aVar2 = j9aVar.E;
                    m89Var.c(user3, null, null, z, j4, p9aVar2 == null ? null : p9aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    m89Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((c9a) arrayList.get(i + 1)).a : (byte) -1;
            m89Var.a = b3 == 1 || b3 == b || b3 == 12;
            m89Var.a(false, j9aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        j9a j9aVar = this.d;
        int i2 = j9aVar.w;
        w73 w73Var = j9aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new d9a(this, j9aVar.getContext(), b2);
                break;
            case 1:
                y97 y97Var = m89.I;
                view = new e9a(i2, w73Var, this, j9aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new d9a(this, j9aVar.getContext(), b);
                break;
            case 3:
                view = new sm4(j9aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                kn4 kn4Var = new kn4(j9aVar.getContext(), w73Var);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(28);
                kn4Var.x = false;
                view = kn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                p42 p42Var = new p42(j9aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, w73Var, this, j9aVar.getContext());
                kva kvaVar = p42Var.d;
                if (i == 7) {
                    kvaVar.setVisibility(8);
                    p42Var.setSubtitle(of6.M0(2131747885, null));
                } else if (i == 8) {
                    kvaVar.setVisibility(8);
                    p42Var.setSubtitle(of6.M0(2131747940, null));
                } else if (i == 10) {
                    kvaVar.setVisibility(0);
                    kvaVar.setText(of6.M0(2131745277, null));
                    p42Var.setSubtitle(of6.M0(2131745279, null));
                } else if (j9aVar.G.j) {
                    kvaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ol.T2(of6.M0(2131750828, null)));
                    boolean L3 = yg7.s1(i2).L3();
                    ma6 ma6Var = p42Var.e;
                    if (!L3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) ol.O2(of6.M0(2131750827, null), -1, 0, new e1a(j9aVar, (byte) 15), null));
                        String M0 = of6.M0(2131748753, null);
                        e1a e1aVar = new e1a(j9aVar, (byte) 15);
                        ((LinearLayout.LayoutParams) ma6Var.getLayoutParams()).topMargin = ol.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i3 = wtb.Ji;
                        rtb rtbVar = p42Var.n;
                        uub.X(textView, i3, rtbVar);
                        textView.setPadding(ol.M(45.0f), ol.M(12.0f), ol.M(45.0f), ol.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(ol.o());
                        textView.setTextSize(1, 15.0f);
                        rw8 rw8Var = new rw8(p42Var.getContext(), (byte) 13);
                        rw8Var.setOnClickListener(new fya(e1aVar, b3));
                        int M = ol.M(8.0f);
                        int i4 = wtb.Fi;
                        int v0 = wtb.v0(i4, rtbVar);
                        int o = lo2.o(wtb.v0(i3, rtbVar), 30);
                        eg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
                        qub M2 = uub.M(i4);
                        qub g = uub.g(i3, 30);
                        rw8Var.setBackground(i0);
                        uub.j(rw8Var, i0, M2, g, rtbVar);
                        d5f.b(rw8Var, 0.05f, 1.5f);
                        rw8Var.addView(textView);
                        kub kubVar = p42Var.a;
                        kubVar.setClipChildren(false);
                        kubVar.addView(rw8Var, sye.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ma6Var.setText(spannableStringBuilder);
                } else {
                    kvaVar.setVisibility(0);
                    if (j9aVar.G.f) {
                        kvaVar.setText(of6.M0(2131747893, null));
                        p42Var.setSubtitle(of6.M0(2131747891, null));
                    } else {
                        kvaVar.setText(of6.M0(2131747850, null));
                        p42Var.setSubtitle(of6.M0(2131747849, null));
                    }
                }
                p42Var.e(false, false);
                view = p42Var;
                break;
            case 6:
                kn4 kn4Var2 = new kn4(j9aVar.getContext(), w73Var);
                kn4Var2.setIsSingleCell(true);
                kn4Var2.setIgnoreHeightCheck(true);
                kn4Var2.setItemsCount(20);
                kn4Var2.setViewType(28);
                kn4Var2.x = false;
                view = kn4Var2;
                break;
            case 11:
            case 12:
                ma6 ma6Var2 = new ma6(j9aVar.getContext(), null);
                ma6Var2.setTextSize(1, 13.0f);
                uub.X(ma6Var2, wtb.y6, w73Var);
                uub.G(ma6Var2, wtb.J6, w73Var);
                int M3 = ol.M(16.0f);
                int M4 = ol.M(21.0f);
                ma6Var2.setPadding(M4, M3, M4, M3);
                ma6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                ma6Var2.setGravity(17);
                ma6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ma6Var2.setText(ol.O2(of6.M0(2131744086, null), -1, 0, new e1a(this, (byte) 14), null));
                } else {
                    ma6Var2.setText(of6.M0(2131745278, null));
                }
                ma6Var2.setLayoutParams(new ad9(-1, -2));
                view = ma6Var2;
                break;
        }
        return new vb9(view);
    }
}
