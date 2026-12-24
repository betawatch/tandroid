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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ima extends to9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ mma d;

    public ima(mma mmaVar) {
        this.d = mmaVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        mma mmaVar = this.d;
        lma lmaVar = mmaVar.I;
        int i = 0;
        if (mmaVar.U) {
            arrayList.add(new fma(0));
            arrayList.add(new fma(6));
        } else {
            arrayList.add(new fma(0));
            if (lmaVar != null) {
                ama amaVar = lmaVar.s;
                boolean z = lmaVar.j;
                if (lmaVar.b() <= 0 && (z || (!lmaVar.e && !lmaVar.m))) {
                    if (!TextUtils.isEmpty(amaVar.c)) {
                        arrayList.add(new fma(7));
                    } else if (z) {
                        arrayList.add(new fma(5));
                    } else if (lmaVar.a <= 0) {
                        arrayList.add(new fma(5));
                    } else if (amaVar.b) {
                        arrayList.add(new fma(8));
                    } else {
                        arrayList.add(new fma(10));
                    }
                }
            }
            if (lmaVar != null) {
                ArrayList arrayList2 = lmaVar.g;
                ArrayList arrayList3 = lmaVar.i;
                if (lmaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new fma((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new fma((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (lmaVar != null) {
                if (lmaVar.e || lmaVar.m) {
                    if (lmaVar.b() <= 0) {
                        arrayList.add(new fma(6));
                    } else {
                        arrayList.add(new fma(4));
                    }
                } else if (lmaVar.k) {
                    arrayList.add(new fma(11));
                } else {
                    ama amaVar2 = lmaVar.s;
                    if (lmaVar.b() < lmaVar.a && TextUtils.isEmpty(amaVar2.c) && !amaVar2.b) {
                        arrayList.add(new fma(12));
                    }
                }
            }
        }
        arrayList.add(new fma(9));
        f();
    }

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((fma) this.c.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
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
        if (vp9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            fma fmaVar = (fma) arrayList.get(i);
            zk9 zk9Var = (zk9) vp9Var.a;
            TL_stories.StoryView storyView = fmaVar.b;
            TL_stories.StoryReaction storyReaction = fmaVar.c;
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
            long n = km3.n(peer);
            mma mmaVar = this.d;
            int i2 = mmaVar.w;
            if (n >= 0) {
                user = pq7.v1(i2).a2(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-n));
                j = n;
                chat = N0;
                user = null;
            }
            boolean remove = mmaVar.J.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = pm9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        zk9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        zk9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        sma smaVar = mmaVar.H;
                        zk9Var.c(user2, chat, null, false, j3, smaVar == null ? null : smaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((fma) arrayList.get(i + 1)).a : (byte) -1;
                    zk9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    zk9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = pm9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                zk9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    sma smaVar2 = mmaVar.H;
                    zk9Var.c(user3, null, null, z, j4, smaVar2 == null ? null : smaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    zk9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((fma) arrayList.get(i + 1)).a : (byte) -1;
            zk9Var.a = b3 == 1 || b3 == b || b3 == 12;
            zk9Var.a(false, mmaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        mma mmaVar = this.d;
        int i2 = mmaVar.w;
        cb3 cb3Var = mmaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new gma(this, mmaVar.getContext(), b2);
                break;
            case 1:
                kj7 kj7Var = zk9.L;
                view = new hma(i2, cb3Var, this, mmaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new gma(this, mmaVar.getContext(), b);
                break;
            case 3:
                view = new ws4(mmaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                pt4 pt4Var = new pt4(mmaVar.getContext(), cb3Var);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(28);
                pt4Var.x = false;
                view = pt4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                t62 t62Var = new t62(mmaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, cb3Var, this, mmaVar.getContext());
                e9b e9bVar = t62Var.d;
                if (i == 7) {
                    e9bVar.setVisibility(8);
                    t62Var.setSubtitle(xo6.M0(2131747733, null));
                } else if (i == 8) {
                    e9bVar.setVisibility(8);
                    t62Var.setSubtitle(xo6.M0(2131747788, null));
                } else if (i == 10) {
                    e9bVar.setVisibility(0);
                    e9bVar.setText(xo6.M0(2131745115, null));
                    t62Var.setSubtitle(xo6.M0(2131745117, null));
                } else if (mmaVar.J.j) {
                    e9bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131750794, null)));
                    boolean R3 = pq7.v1(i2).R3();
                    vj6 vj6Var = t62Var.e;
                    if (!R3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) cn.R2(xo6.M0(2131750793, null), -1, 0, new fka(mmaVar, (byte) 3), null));
                        String M0 = xo6.M0(2131748646, null);
                        fka fkaVar = new fka(mmaVar, (byte) 3);
                        ((LinearLayout.LayoutParams) vj6Var.getLayoutParams()).topMargin = cn.M(12.0f);
                        TextView textView = new TextView(t62Var.getContext());
                        textView.setText(M0);
                        int i3 = l8c.Bi;
                        h8c h8cVar = t62Var.n;
                        n9c.X(textView, i3, h8cVar);
                        textView.setPadding(cn.M(45.0f), cn.M(12.0f), cn.M(45.0f), cn.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(cn.o());
                        textView.setTextSize(1, 15.0f);
                        p89 p89Var = new p89(t62Var.getContext(), (byte) 12);
                        p89Var.setOnClickListener(new rxa(fkaVar, (byte) 16));
                        int M = cn.M(8.0f);
                        int i4 = l8c.xi;
                        int u0 = l8c.u0(i4, h8cVar);
                        int p = or2.p(l8c.u0(i3, h8cVar), 30);
                        l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
                        j9c M2 = n9c.M(i4);
                        j9c g = n9c.g(i3, 30);
                        p89Var.setBackground(h0);
                        n9c.j(p89Var, h0, M2, g, h8cVar);
                        anf.b(p89Var, 0.05f, 1.5f);
                        p89Var.addView(textView);
                        z8c z8cVar = t62Var.a;
                        z8cVar.setClipChildren(false);
                        z8cVar.addView(p89Var, mgf.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    vj6Var.setText(spannableStringBuilder);
                } else {
                    e9bVar.setVisibility(0);
                    if (mmaVar.J.f) {
                        e9bVar.setText(xo6.M0(2131747741, null));
                        t62Var.setSubtitle(xo6.M0(2131747739, null));
                    } else {
                        e9bVar.setText(xo6.M0(2131747698, null));
                        t62Var.setSubtitle(xo6.M0(2131747697, null));
                    }
                }
                t62Var.e(false, false);
                view = t62Var;
                break;
            case 6:
                pt4 pt4Var2 = new pt4(mmaVar.getContext(), cb3Var);
                pt4Var2.setIsSingleCell(true);
                pt4Var2.setIgnoreHeightCheck(true);
                pt4Var2.setItemsCount(20);
                pt4Var2.setViewType(28);
                pt4Var2.x = false;
                view = pt4Var2;
                break;
            case 11:
            case 12:
                vj6 vj6Var2 = new vj6(mmaVar.getContext(), null);
                vj6Var2.setTextSize(1, 13.0f);
                n9c.X(vj6Var2, l8c.s6, cb3Var);
                n9c.G(vj6Var2, l8c.D6, cb3Var);
                int M3 = cn.M(16.0f);
                int M4 = cn.M(21.0f);
                vj6Var2.setPadding(M4, M3, M4, M3);
                vj6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                vj6Var2.setGravity(17);
                vj6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    vj6Var2.setText(cn.R2(xo6.M0(2131743893, null), -1, 0, new fka(this, (byte) 2), null));
                } else {
                    vj6Var2.setText(xo6.M0(2131745116, null));
                }
                vj6Var2.setLayoutParams(new hp9(-1, -2));
                view = vj6Var2;
                break;
        }
        return new eo9(view);
    }
}
