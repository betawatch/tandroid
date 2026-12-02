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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class g9a extends lc9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ k9a d;

    public g9a(k9a k9aVar) {
        this.d = k9aVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k9a k9aVar = this.d;
        j9a j9aVar = k9aVar.F;
        int i = 0;
        if (k9aVar.R) {
            arrayList.add(new d9a(0));
            arrayList.add(new d9a(6));
        } else {
            arrayList.add(new d9a(0));
            if (j9aVar != null) {
                y8a y8aVar = j9aVar.s;
                boolean z = j9aVar.j;
                if (j9aVar.b() <= 0 && (z || (!j9aVar.e && !j9aVar.m))) {
                    if (!TextUtils.isEmpty(y8aVar.c)) {
                        arrayList.add(new d9a(7));
                    } else if (z) {
                        arrayList.add(new d9a(5));
                    } else if (j9aVar.a <= 0) {
                        arrayList.add(new d9a(5));
                    } else if (y8aVar.b) {
                        arrayList.add(new d9a(8));
                    } else {
                        arrayList.add(new d9a(10));
                    }
                }
            }
            if (j9aVar != null) {
                ArrayList arrayList2 = j9aVar.g;
                ArrayList arrayList3 = j9aVar.i;
                if (j9aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new d9a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new d9a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (j9aVar != null) {
                if (j9aVar.e || j9aVar.m) {
                    if (j9aVar.b() <= 0) {
                        arrayList.add(new d9a(6));
                    } else {
                        arrayList.add(new d9a(4));
                    }
                } else if (j9aVar.k) {
                    arrayList.add(new d9a(11));
                } else {
                    y8a y8aVar2 = j9aVar.s;
                    if (j9aVar.b() < j9aVar.a && TextUtils.isEmpty(y8aVar2.c) && !y8aVar2.b) {
                        arrayList.add(new d9a(12));
                    }
                }
            }
        }
        arrayList.add(new d9a(9));
        f();
    }

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((d9a) this.c.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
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
        if (pd9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            d9a d9aVar = (d9a) arrayList.get(i);
            n89 n89Var = (n89) pd9Var.a;
            TL_stories.StoryView storyView = d9aVar.b;
            TL_stories.StoryReaction storyReaction = d9aVar.c;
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
            k9a k9aVar = this.d;
            int i2 = k9aVar.w;
            if (n >= 0) {
                user = zg7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = k9aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = fa9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        n89Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        n89Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        q9a q9aVar = k9aVar.E;
                        n89Var.c(user2, chat, null, false, j3, q9aVar == null ? null : q9aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((d9a) arrayList.get(i + 1)).a : (byte) -1;
                    n89Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    n89Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = fa9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                n89Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    q9a q9aVar2 = k9aVar.E;
                    n89Var.c(user3, null, null, z, j4, q9aVar2 == null ? null : q9aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    n89Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((d9a) arrayList.get(i + 1)).a : (byte) -1;
            n89Var.a = b3 == 1 || b3 == b || b3 == 12;
            n89Var.a(false, k9aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        k9a k9aVar = this.d;
        int i2 = k9aVar.w;
        w73 w73Var = k9aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new e9a(this, k9aVar.getContext(), b2);
                break;
            case 1:
                z97 z97Var = n89.I;
                view = new f9a(i2, w73Var, this, k9aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new e9a(this, k9aVar.getContext(), b);
                break;
            case 3:
                view = new tm4(k9aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ln4 ln4Var = new ln4(k9aVar.getContext(), w73Var);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(28);
                ln4Var.x = false;
                view = ln4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                p42 p42Var = new p42(k9aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, w73Var, this, k9aVar.getContext());
                lva lvaVar = p42Var.d;
                if (i == 7) {
                    lvaVar.setVisibility(8);
                    p42Var.setSubtitle(pf6.M0(2131747885, null));
                } else if (i == 8) {
                    lvaVar.setVisibility(8);
                    p42Var.setSubtitle(pf6.M0(2131747940, null));
                } else if (i == 10) {
                    lvaVar.setVisibility(0);
                    lvaVar.setText(pf6.M0(2131745277, null));
                    p42Var.setSubtitle(pf6.M0(2131745279, null));
                } else if (k9aVar.G.j) {
                    lvaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ol.T2(pf6.M0(2131750828, null)));
                    boolean L3 = zg7.s1(i2).L3();
                    na6 na6Var = p42Var.e;
                    if (!L3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) ol.O2(pf6.M0(2131750827, null), -1, 0, new f1a(k9aVar, (byte) 15), null));
                        String M0 = pf6.M0(2131748753, null);
                        f1a f1aVar = new f1a(k9aVar, (byte) 15);
                        ((LinearLayout.LayoutParams) na6Var.getLayoutParams()).topMargin = ol.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i3 = xtb.Ji;
                        stb stbVar = p42Var.n;
                        vub.X(textView, i3, stbVar);
                        textView.setPadding(ol.M(45.0f), ol.M(12.0f), ol.M(45.0f), ol.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(ol.o());
                        textView.setTextSize(1, 15.0f);
                        sw8 sw8Var = new sw8(p42Var.getContext(), (byte) 13);
                        sw8Var.setOnClickListener(new gya(f1aVar, b3));
                        int M = ol.M(8.0f);
                        int i4 = xtb.Fi;
                        int v0 = xtb.v0(i4, stbVar);
                        int o = lo2.o(xtb.v0(i3, stbVar), 30);
                        eg0 i0 = xtb.i0(M, M, M, M, v0, o, o);
                        rub M2 = vub.M(i4);
                        rub g = vub.g(i3, 30);
                        sw8Var.setBackground(i0);
                        vub.j(sw8Var, i0, M2, g, stbVar);
                        e5f.b(sw8Var, 0.05f, 1.5f);
                        sw8Var.addView(textView);
                        lub lubVar = p42Var.a;
                        lubVar.setClipChildren(false);
                        lubVar.addView(sw8Var, tye.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    na6Var.setText(spannableStringBuilder);
                } else {
                    lvaVar.setVisibility(0);
                    if (k9aVar.G.f) {
                        lvaVar.setText(pf6.M0(2131747893, null));
                        p42Var.setSubtitle(pf6.M0(2131747891, null));
                    } else {
                        lvaVar.setText(pf6.M0(2131747850, null));
                        p42Var.setSubtitle(pf6.M0(2131747849, null));
                    }
                }
                p42Var.e(false, false);
                view = p42Var;
                break;
            case 6:
                ln4 ln4Var2 = new ln4(k9aVar.getContext(), w73Var);
                ln4Var2.setIsSingleCell(true);
                ln4Var2.setIgnoreHeightCheck(true);
                ln4Var2.setItemsCount(20);
                ln4Var2.setViewType(28);
                ln4Var2.x = false;
                view = ln4Var2;
                break;
            case 11:
            case 12:
                na6 na6Var2 = new na6(k9aVar.getContext(), null);
                na6Var2.setTextSize(1, 13.0f);
                vub.X(na6Var2, xtb.y6, w73Var);
                vub.G(na6Var2, xtb.J6, w73Var);
                int M3 = ol.M(16.0f);
                int M4 = ol.M(21.0f);
                na6Var2.setPadding(M4, M3, M4, M3);
                na6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                na6Var2.setGravity(17);
                na6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    na6Var2.setText(ol.O2(pf6.M0(2131744086, null), -1, 0, new f1a(this, (byte) 14), null));
                } else {
                    na6Var2.setText(pf6.M0(2131745278, null));
                }
                na6Var2.setLayoutParams(new bd9(-1, -2));
                view = na6Var2;
                break;
        }
        return new wb9(view);
    }
}
