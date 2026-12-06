// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class np8 extends xd9 {
    public final Context r;
    public final /* synthetic */ rp8 s;

    public np8(rp8 rp8Var, Context context) {
        this.s = rp8Var;
        this.r = context;
    }

    @Override // kd9
    public final String F(int i) {
        return null;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        qp8 qp8Var = (qp8) this.s.s1.get(i - 1);
        int b = qp8Var.b() + 1;
        if (TextUtils.isEmpty(qp8Var.c) && !qp8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // xd9
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((qp8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(ai3.n(((TLRPC.MessagePeerVote) ((qp8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // xd9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((qp8) this.s.s1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // xd9
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override // xd9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        rp8 rp8Var = this.s;
        TLRPC.Poll poll = rp8Var.o1;
        k97 k97Var = rp8Var.n1;
        if (view == null) {
            view = new mp8(this, this.r);
        }
        pp8 pp8Var = (pp8) view;
        if (i == 0) {
            pp8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        qp8 qp8Var = (qp8) rp8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, qp8Var.d) && ((op8) rp8Var.r1.get(qp8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (k97Var != null && k97Var.L2 && (message = k97Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= k97Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) k97Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i2++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                pp8Var.a(str, arrayList, rp8Var.z0(qp8Var.d), qp8Var.a, qp8Var.a(), false);
                pp8Var.setTag(R.id.object_tag, qp8Var);
                return view;
            }
        }
        return view;
    }

    @Override // xd9
    public final boolean V(int i, int i2, ef9 ef9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.v1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        rp8 rp8Var = this.s;
        TLRPC.Poll poll = rp8Var.o1;
        ArrayList arrayList2 = rp8Var.s1;
        k97 k97Var = rp8Var.n1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                qp8 qp8Var = (qp8) arrayList2.get(i - 1);
                ((ksb) view).o(R.drawable.arrow_more, fg6.G(qp8Var.a - qp8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        pp8 pp8Var = (pp8) view;
        qp8 qp8Var2 = (qp8) arrayList2.get(i - 1);
        ArrayList arrayList3 = qp8Var2.b;
        byte[] bArr = qp8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((op8) rp8Var.r1.get(qp8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (k97Var != null && k97Var.L2 && (message = k97Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= k97Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) k97Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                pp8Var.a(str, arrayList, rp8Var.z0(bArr), qp8Var2.a, qp8Var2.a(), false);
                pp8Var.setTag(R.id.object_tag, qp8Var2);
                return;
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        rp8 rp8Var = this.s;
        View view2 = rp8Var.t1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(rp8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            ksb ksbVar = new ksb(23, context, true);
            ksbVar.setOffsetFromImage(65);
            qwb.h(svb.h5, rp8Var.H0, ksbVar);
            ksbVar.g(svb.N6, svb.q6);
            view = ksbVar;
        } else {
            View mp8Var = new mp8(this, context);
            mp8Var.setTag(-33024);
            view = mp8Var;
        }
        return new md9(view);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            int b = ef9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) ef9Var.a;
            rp8 rp8Var = this.s;
            qp8 qp8Var = (qp8) rp8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) qp8Var.b.get(Q);
            TLObject b2 = qh7.s1(rp8Var.a).b2(ai3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == qp8Var.b() - 1 && TextUtils.isEmpty(qp8Var.c) && !qp8Var.e) ? false : true;
            gf0 gf0Var = pollVotesAlert$UserCell.a;
            tta ttaVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(fg6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(fg6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = b2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                ttaVar.l("", false);
                gf0Var.setImageDrawable(null);
            } else {
                uc0 uc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    uc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        uc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = ijc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = f10.f(ttaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = f10.f(ttaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                ttaVar.l(pollVotesAlert$UserCell.r, false);
                r9b r9bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = svb.z9;
                rp8 rp8Var2 = pollVotesAlert$UserCell.F;
                in inVar = rp8.H1;
                ttaVar.i(r9bVar.b(user3, chat3, svb.w0(i2, rp8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    gf0Var.g(chat4, uc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        gf0Var.g(user4, uc0Var);
                    } else {
                        gf0Var.setImageDrawable(uc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList == null) {
                if (pollVotesAlert$UserCell.x) {
                    return;
                }
                pollVotesAlert$UserCell.y = 0.0f;
            } else {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, rp8.H1, 1.0f, 0.0f));
            }
        }
    }
}
