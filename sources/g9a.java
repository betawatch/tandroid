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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            long n = vh3.n(peer);
            k9a k9aVar = this.d;
            int i2 = k9aVar.w;
            if (n >= 0) {
                user = ah7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-n));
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
                        boolean z2 = (reaction2 == null || (str = ga9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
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
            if (reaction3 == null || (str2 = ga9.d(reaction3).f) == null || !str2.equals("❤")) {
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
        x73 x73Var = k9aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new e9a(this, k9aVar.getContext(), b2);
                break;
            case 1:
                aa7 aa7Var = n89.I;
                view = new f9a(i2, x73Var, this, k9aVar.getContext());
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
                mn4 mn4Var = new mn4(k9aVar.getContext(), x73Var);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(28);
                mn4Var.x = false;
                view = mn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                q42 q42Var = new q42(k9aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, x73Var, this, k9aVar.getContext());
                lva lvaVar = q42Var.d;
                if (i == 7) {
                    lvaVar.setVisibility(8);
                    q42Var.setSubtitle(qf6.M0(2131747885, null));
                } else if (i == 8) {
                    lvaVar.setVisibility(8);
                    q42Var.setSubtitle(qf6.M0(2131747940, null));
                } else if (i == 10) {
                    lvaVar.setVisibility(0);
                    lvaVar.setText(qf6.M0(2131745274, null));
                    q42Var.setSubtitle(qf6.M0(2131745276, null));
                } else if (k9aVar.G.j) {
                    lvaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pl.U2(qf6.M0(2131750828, null)));
                    boolean N3 = ah7.s1(i2).N3();
                    oa6 oa6Var = q42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) pl.P2(qf6.M0(2131750827, null), -1, 0, new d1a(k9aVar, (byte) 16), null));
                        String M0 = qf6.M0(2131748753, null);
                        d1a d1aVar = new d1a(k9aVar, (byte) 16);
                        ((LinearLayout.LayoutParams) oa6Var.getLayoutParams()).topMargin = pl.M(12.0f);
                        TextView textView = new TextView(q42Var.getContext());
                        textView.setText(M0);
                        int i3 = wtb.Ji;
                        stb stbVar = q42Var.n;
                        uub.X(textView, i3, stbVar);
                        textView.setPadding(pl.M(45.0f), pl.M(12.0f), pl.M(45.0f), pl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(pl.o());
                        textView.setTextSize(1, 15.0f);
                        sw8 sw8Var = new sw8(q42Var.getContext(), (byte) 13);
                        sw8Var.setOnClickListener(new gya(d1aVar, b3));
                        int M = pl.M(8.0f);
                        int i4 = wtb.Fi;
                        int v0 = wtb.v0(i4, stbVar);
                        int o = mo2.o(wtb.v0(i3, stbVar), 30);
                        fg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
                        qub M2 = uub.M(i4);
                        qub g = uub.g(i3, 30);
                        sw8Var.setBackground(i0);
                        uub.j(sw8Var, i0, M2, g, stbVar);
                        d5f.b(sw8Var, 0.05f, 1.5f);
                        sw8Var.addView(textView);
                        kub kubVar = q42Var.a;
                        kubVar.setClipChildren(false);
                        kubVar.addView(sw8Var, sye.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    oa6Var.setText(spannableStringBuilder);
                } else {
                    lvaVar.setVisibility(0);
                    if (k9aVar.G.f) {
                        lvaVar.setText(qf6.M0(2131747893, null));
                        q42Var.setSubtitle(qf6.M0(2131747891, null));
                    } else {
                        lvaVar.setText(qf6.M0(2131747850, null));
                        q42Var.setSubtitle(qf6.M0(2131747849, null));
                    }
                }
                q42Var.e(false, false);
                view = q42Var;
                break;
            case 6:
                mn4 mn4Var2 = new mn4(k9aVar.getContext(), x73Var);
                mn4Var2.setIsSingleCell(true);
                mn4Var2.setIgnoreHeightCheck(true);
                mn4Var2.setItemsCount(20);
                mn4Var2.setViewType(28);
                mn4Var2.x = false;
                view = mn4Var2;
                break;
            case 11:
            case 12:
                oa6 oa6Var2 = new oa6(k9aVar.getContext(), null);
                oa6Var2.setTextSize(1, 13.0f);
                uub.X(oa6Var2, wtb.y6, x73Var);
                uub.G(oa6Var2, wtb.J6, x73Var);
                int M3 = pl.M(16.0f);
                int M4 = pl.M(21.0f);
                oa6Var2.setPadding(M4, M3, M4, M3);
                oa6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                oa6Var2.setGravity(17);
                oa6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    oa6Var2.setText(pl.P2(qf6.M0(2131744083, null), -1, 0, new d1a(this, (byte) 15), null));
                } else {
                    oa6Var2.setText(qf6.M0(2131745275, null));
                }
                oa6Var2.setLayoutParams(new bd9(-1, -2));
                view = oa6Var2;
                break;
        }
        return new wb9(view);
    }
}
