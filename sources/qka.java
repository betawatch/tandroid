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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qka extends an9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ uka d;

    public qka(uka ukaVar) {
        this.d = ukaVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        uka ukaVar = this.d;
        tka tkaVar = ukaVar.I;
        int i = 0;
        if (ukaVar.U) {
            arrayList.add(new nka(0));
            arrayList.add(new nka(6));
        } else {
            arrayList.add(new nka(0));
            if (tkaVar != null) {
                ika ikaVar = tkaVar.s;
                boolean z = tkaVar.j;
                if (tkaVar.b() <= 0 && (z || (!tkaVar.e && !tkaVar.m))) {
                    if (!TextUtils.isEmpty(ikaVar.c)) {
                        arrayList.add(new nka(7));
                    } else if (z) {
                        arrayList.add(new nka(5));
                    } else if (tkaVar.a <= 0) {
                        arrayList.add(new nka(5));
                    } else if (ikaVar.b) {
                        arrayList.add(new nka(8));
                    } else {
                        arrayList.add(new nka(10));
                    }
                }
            }
            if (tkaVar != null) {
                ArrayList arrayList2 = tkaVar.g;
                ArrayList arrayList3 = tkaVar.i;
                if (tkaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new nka((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new nka((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (tkaVar != null) {
                if (tkaVar.e || tkaVar.m) {
                    if (tkaVar.b() <= 0) {
                        arrayList.add(new nka(6));
                    } else {
                        arrayList.add(new nka(4));
                    }
                } else if (tkaVar.k) {
                    arrayList.add(new nka(11));
                } else {
                    ika ikaVar2 = tkaVar.s;
                    if (tkaVar.b() < tkaVar.a && TextUtils.isEmpty(ikaVar2.c) && !ikaVar2.b) {
                        arrayList.add(new nka(12));
                    }
                }
            }
        }
        arrayList.add(new nka(9));
        f();
    }

    @Override // gn9
    public final int b() {
        return this.c.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((nka) this.c.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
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
        if (co9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            nka nkaVar = (nka) arrayList.get(i);
            ej9 ej9Var = (ej9) co9Var.a;
            TL_stories.StoryView storyView = nkaVar.b;
            TL_stories.StoryReaction storyReaction = nkaVar.c;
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
            long n = gl3.n(peer);
            uka ukaVar = this.d;
            int i2 = ukaVar.w;
            if (n >= 0) {
                user = ep7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = ukaVar.J.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = vk9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        ej9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ej9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        ala alaVar = ukaVar.H;
                        ej9Var.c(user2, chat, null, false, j3, alaVar == null ? null : alaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((nka) arrayList.get(i + 1)).a : (byte) -1;
                    ej9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    ej9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = vk9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                ej9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    ala alaVar2 = ukaVar.H;
                    ej9Var.c(user3, null, null, z, j4, alaVar2 == null ? null : alaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    ej9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((nka) arrayList.get(i + 1)).a : (byte) -1;
            ej9Var.a = b3 == 1 || b3 == b || b3 == 12;
            ej9Var.a(false, ukaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        uka ukaVar = this.d;
        int i2 = ukaVar.w;
        y93 y93Var = ukaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new oka(this, ukaVar.getContext(), b2);
                break;
            case 1:
                zh7 zh7Var = ej9.L;
                view = new pka(i2, y93Var, this, ukaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new oka(this, ukaVar.getContext(), b);
                break;
            case 3:
                view = new qr4(ukaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                js4 js4Var = new js4(ukaVar.getContext(), y93Var);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(28);
                js4Var.x = false;
                view = js4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                w52 w52Var = new w52(ukaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, y93Var, this, ukaVar.getContext());
                h7b h7bVar = w52Var.d;
                if (i == 7) {
                    h7bVar.setVisibility(8);
                    w52Var.setSubtitle(on6.M0(2131747777, null));
                } else if (i == 8) {
                    h7bVar.setVisibility(8);
                    w52Var.setSubtitle(on6.M0(2131747832, null));
                } else if (i == 10) {
                    h7bVar.setVisibility(0);
                    h7bVar.setText(on6.M0(2131745160, null));
                    w52Var.setSubtitle(on6.M0(2131745162, null));
                } else if (ukaVar.J.j) {
                    h7bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131750830, null)));
                    boolean N3 = ep7.s1(i2).N3();
                    mi6 mi6Var = w52Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) cm.Q2(on6.M0(2131750829, null), -1, 0, new w0a(ukaVar, (byte) 29), null));
                        String M0 = on6.M0(2131748692, null);
                        w0a w0aVar = new w0a(ukaVar, (byte) 29);
                        ((LinearLayout.LayoutParams) mi6Var.getLayoutParams()).topMargin = cm.M(12.0f);
                        TextView textView = new TextView(w52Var.getContext());
                        textView.setText(M0);
                        int i3 = j6c.Bi;
                        f6c f6cVar = w52Var.n;
                        m7c.X(textView, i3, f6cVar);
                        textView.setPadding(cm.M(45.0f), cm.M(12.0f), cm.M(45.0f), cm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(cm.o());
                        textView.setTextSize(1, 15.0f);
                        d79 d79Var = new d79(w52Var.getContext(), (byte) 12);
                        d79Var.setOnClickListener(new wya(w0aVar, (byte) 14));
                        int M = cm.M(8.0f);
                        int i4 = j6c.xi;
                        int u0 = j6c.u0(i4, f6cVar);
                        int o = lq2.o(j6c.u0(i3, f6cVar), 30);
                        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
                        i7c M2 = m7c.M(i4);
                        i7c g = m7c.g(i3, 30);
                        d79Var.setBackground(g0);
                        m7c.j(d79Var, g0, M2, g, f6cVar);
                        nkf.b(d79Var, 0.05f, 1.5f);
                        d79Var.addView(textView);
                        y6c y6cVar = w52Var.a;
                        y6cVar.setClipChildren(false);
                        y6cVar.addView(d79Var, zdf.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    mi6Var.setText(spannableStringBuilder);
                } else {
                    h7bVar.setVisibility(0);
                    if (ukaVar.J.f) {
                        h7bVar.setText(on6.M0(2131747785, null));
                        w52Var.setSubtitle(on6.M0(2131747783, null));
                    } else {
                        h7bVar.setText(on6.M0(2131747742, null));
                        w52Var.setSubtitle(on6.M0(2131747741, null));
                    }
                }
                w52Var.e(false, false);
                view = w52Var;
                break;
            case 6:
                js4 js4Var2 = new js4(ukaVar.getContext(), y93Var);
                js4Var2.setIsSingleCell(true);
                js4Var2.setIgnoreHeightCheck(true);
                js4Var2.setItemsCount(20);
                js4Var2.setViewType(28);
                js4Var2.x = false;
                view = js4Var2;
                break;
            case 11:
            case 12:
                mi6 mi6Var2 = new mi6(ukaVar.getContext(), null);
                mi6Var2.setTextSize(1, 13.0f);
                m7c.X(mi6Var2, j6c.s6, y93Var);
                m7c.G(mi6Var2, j6c.D6, y93Var);
                int M3 = cm.M(16.0f);
                int M4 = cm.M(21.0f);
                mi6Var2.setPadding(M4, M3, M4, M3);
                mi6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                mi6Var2.setGravity(17);
                mi6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    mi6Var2.setText(cm.Q2(on6.M0(2131743967, null), -1, 0, new w0a(this, (byte) 28), null));
                } else {
                    mi6Var2.setText(on6.M0(2131745161, null));
                }
                mi6Var2.setLayoutParams(new on9(-1, -2));
                view = mi6Var2;
                break;
        }
        return new lm9(view);
    }
}
