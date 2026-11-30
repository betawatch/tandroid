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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g6a extends k99 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ k6a d;

    public g6a(k6a k6aVar) {
        this.d = k6aVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k6a k6aVar = this.d;
        j6a j6aVar = k6aVar.F;
        int i = 0;
        if (k6aVar.R) {
            arrayList.add(new d6a(0));
            arrayList.add(new d6a(6));
        } else {
            arrayList.add(new d6a(0));
            if (j6aVar != null) {
                y5a y5aVar = j6aVar.s;
                boolean z = j6aVar.j;
                if (j6aVar.b() <= 0 && (z || (!j6aVar.e && !j6aVar.m))) {
                    if (!TextUtils.isEmpty(y5aVar.c)) {
                        arrayList.add(new d6a(7));
                    } else if (z) {
                        arrayList.add(new d6a(5));
                    } else if (j6aVar.a <= 0) {
                        arrayList.add(new d6a(5));
                    } else if (y5aVar.b) {
                        arrayList.add(new d6a(8));
                    } else {
                        arrayList.add(new d6a(10));
                    }
                }
            }
            if (j6aVar != null) {
                ArrayList arrayList2 = j6aVar.g;
                ArrayList arrayList3 = j6aVar.i;
                if (j6aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new d6a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new d6a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (j6aVar != null) {
                if (j6aVar.e || j6aVar.m) {
                    if (j6aVar.b() <= 0) {
                        arrayList.add(new d6a(6));
                    } else {
                        arrayList.add(new d6a(4));
                    }
                } else if (j6aVar.k) {
                    arrayList.add(new d6a(11));
                } else {
                    y5a y5aVar2 = j6aVar.s;
                    if (j6aVar.b() < j6aVar.a && TextUtils.isEmpty(y5aVar2.c) && !y5aVar2.b) {
                        arrayList.add(new d6a(12));
                    }
                }
            }
        }
        arrayList.add(new d6a(9));
        f();
    }

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((d6a) this.c.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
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
        if (na9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            d6a d6aVar = (d6a) arrayList.get(i);
            m59 m59Var = (m59) na9Var.a;
            TL_stories.StoryView storyView = d6aVar.b;
            TL_stories.StoryReaction storyReaction = d6aVar.c;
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
            long n = fg3.n(peer);
            k6a k6aVar = this.d;
            int i2 = k6aVar.w;
            if (n >= 0) {
                user = ce7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = k6aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = e79.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        m59Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        m59Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        q6a q6aVar = k6aVar.E;
                        m59Var.c(user2, chat, null, false, j3, q6aVar == null ? null : q6aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((d6a) arrayList.get(i + 1)).a : (byte) -1;
                    m59Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    m59Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = e79.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                m59Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    q6a q6aVar2 = k6aVar.E;
                    m59Var.c(user3, null, null, z, j4, q6aVar2 == null ? null : q6aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    m59Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((d6a) arrayList.get(i + 1)).a : (byte) -1;
            m59Var.a = b3 == 1 || b3 == b || b3 == 12;
            m59Var.a(false, k6aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        k6a k6aVar = this.d;
        int i2 = k6aVar.w;
        g63 g63Var = k6aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new e6a(this, k6aVar.getContext(), b2);
                break;
            case 1:
                d77 d77Var = m59.I;
                view = new f6a(i2, g63Var, this, k6aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new e6a(this, k6aVar.getContext(), b);
                break;
            case 3:
                view = new wk4(k6aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                pl4 pl4Var = new pl4(k6aVar.getContext(), g63Var);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(28);
                pl4Var.x = false;
                view = pl4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                m32 m32Var = new m32(k6aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, g63Var, this, k6aVar.getContext());
                fsa fsaVar = m32Var.d;
                if (i == 7) {
                    fsaVar.setVisibility(8);
                    m32Var.setSubtitle(sc6.M0(2131747890, null));
                } else if (i == 8) {
                    fsaVar.setVisibility(8);
                    m32Var.setSubtitle(sc6.M0(2131747945, null));
                } else if (i == 10) {
                    fsaVar.setVisibility(0);
                    fsaVar.setText(sc6.M0(2131745282, null));
                    m32Var.setSubtitle(sc6.M0(2131745284, null));
                } else if (k6aVar.G.j) {
                    fsaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(sc6.M0(2131750828, null)));
                    boolean M3 = ce7.s1(i2).M3();
                    s76 s76Var = m32Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(sc6.M0(2131750827, null), -1, 0, new jz9(k6aVar, (byte) 12), null));
                        String M0 = sc6.M0(2131748756, null);
                        jz9 jz9Var = new jz9(k6aVar, (byte) 12);
                        ((LinearLayout.LayoutParams) s76Var.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(m32Var.getContext());
                        textView.setText(M0);
                        int i3 = pqb.Ji;
                        kqb kqbVar = m32Var.n;
                        nrb.X(textView, i3, kqbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        ot8 ot8Var = new ot8(m32Var.getContext(), (byte) 13);
                        ot8Var.setOnClickListener(new ava(jz9Var, b3));
                        int M = gl.M(8.0f);
                        int i4 = pqb.Fi;
                        int v0 = pqb.v0(i4, kqbVar);
                        int o = en2.o(pqb.v0(i3, kqbVar), 30);
                        hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
                        jrb M2 = nrb.M(i4);
                        jrb g = nrb.g(i3, 30);
                        ot8Var.setBackground(i0);
                        nrb.j(ot8Var, i0, M2, g, kqbVar);
                        g1f.b(ot8Var, 0.05f, 1.5f);
                        ot8Var.addView(textView);
                        drb drbVar = m32Var.a;
                        drbVar.setClipChildren(false);
                        drbVar.addView(ot8Var, que.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    s76Var.setText(spannableStringBuilder);
                } else {
                    fsaVar.setVisibility(0);
                    if (k6aVar.G.f) {
                        fsaVar.setText(sc6.M0(2131747898, null));
                        m32Var.setSubtitle(sc6.M0(2131747896, null));
                    } else {
                        fsaVar.setText(sc6.M0(2131747855, null));
                        m32Var.setSubtitle(sc6.M0(2131747854, null));
                    }
                }
                m32Var.e(false, false);
                view = m32Var;
                break;
            case 6:
                pl4 pl4Var2 = new pl4(k6aVar.getContext(), g63Var);
                pl4Var2.setIsSingleCell(true);
                pl4Var2.setIgnoreHeightCheck(true);
                pl4Var2.setItemsCount(20);
                pl4Var2.setViewType(28);
                pl4Var2.x = false;
                view = pl4Var2;
                break;
            case 11:
            case 12:
                s76 s76Var2 = new s76(k6aVar.getContext(), null);
                s76Var2.setTextSize(1, 13.0f);
                nrb.X(s76Var2, pqb.y6, g63Var);
                nrb.G(s76Var2, pqb.J6, g63Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                s76Var2.setPadding(M5, M4, M5, M4);
                s76Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                s76Var2.setGravity(17);
                s76Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    s76Var2.setText(gl.O2(sc6.M0(2131744092, null), -1, 0, new jz9(this, (byte) 11), null));
                } else {
                    s76Var2.setText(sc6.M0(2131745283, null));
                }
                s76Var2.setLayoutParams(new z99(-1, -2));
                view = s76Var2;
                break;
        }
        return new v89(view);
    }
}
