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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class et8 extends wh9 {
    public final Context r;
    public final /* synthetic */ it8 s;

    public et8(it8 it8Var, Context context) {
        this.s = it8Var;
        this.r = context;
    }

    @Override // jh9
    public final String F(int i) {
        return null;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wh9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ht8 ht8Var = (ht8) this.s.s1.get(i - 1);
        int b = ht8Var.b() + 1;
        if (TextUtils.isEmpty(ht8Var.c) && !ht8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // wh9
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
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((ht8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(qi3.n(((TLRPC.MessagePeerVote) ((ht8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // wh9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((ht8) this.s.s1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // wh9
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override // wh9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        it8 it8Var = this.s;
        TLRPC.Poll poll = it8Var.o1;
        fc7 fc7Var = it8Var.n1;
        if (view == null) {
            view = new dt8(this, this.r);
        }
        gt8 gt8Var = (gt8) view;
        if (i == 0) {
            gt8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ht8 ht8Var = (ht8) it8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ht8Var.d) && ((ft8) it8Var.r1.get(ht8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (fc7Var != null && fc7Var.M2 && (message = fc7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= fc7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fc7Var.k.translatedPoll.b.get(i2);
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
                gt8Var.a(str, arrayList, it8Var.A0(ht8Var.d), ht8Var.a, ht8Var.a(), false);
                gt8Var.setTag(R.id.object_tag, ht8Var);
                return view;
            }
        }
        return view;
    }

    @Override // wh9
    public final boolean V(int i, int i2, cj9 cj9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.v1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // wh9
    public final void W(int i, int i2, cj9 cj9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        it8 it8Var = this.s;
        TLRPC.Poll poll = it8Var.o1;
        ArrayList arrayList2 = it8Var.s1;
        fc7 fc7Var = it8Var.n1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ht8 ht8Var = (ht8) arrayList2.get(i - 1);
                ((gxb) view).o(R.drawable.arrow_more, wi6.G(ht8Var.a - ht8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        gt8 gt8Var = (gt8) view;
        ht8 ht8Var2 = (ht8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ht8Var2.b;
        byte[] bArr = ht8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((ft8) it8Var.r1.get(ht8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (fc7Var != null && fc7Var.M2 && (message = fc7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= fc7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fc7Var.k.translatedPoll.b.get(i4);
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
                gt8Var.a(str, arrayList, it8Var.A0(bArr), ht8Var2.a, ht8Var2.a(), false);
                gt8Var.setTag(R.id.object_tag, ht8Var2);
                return;
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        it8 it8Var = this.s;
        View view2 = it8Var.t1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(it8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            gxb gxbVar = new gxb(23, context, true);
            gxbVar.setOffsetFromImage(65);
            r1c.h(p0c.b5, it8Var.H0, gxbVar);
            gxbVar.g(p0c.H6, p0c.k6);
            view = gxbVar;
        } else {
            View dt8Var = new dt8(this, context);
            dt8Var.setTag(-33024);
            view = dt8Var;
        }
        return new lh9(view);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            int b = cj9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) cj9Var.a;
            it8 it8Var = this.s;
            ht8 ht8Var = (ht8) it8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ht8Var.b.get(Q);
            TLObject d2 = pk7.u1(it8Var.a).d2(qi3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == ht8Var.b() - 1 && TextUtils.isEmpty(ht8Var.c) && !ht8Var.e) ? false : true;
            mf0 mf0Var = pollVotesAlert$UserCell.a;
            xxa xxaVar = pollVotesAlert$UserCell.b;
            if (d2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) d2;
                pollVotesAlert$UserCell.n = null;
            } else if (d2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) d2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(wi6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(wi6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = d2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (d2 == null) {
                xxaVar.l("", false);
                mf0Var.setImageDrawable(null);
            } else {
                ad0 ad0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    ad0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = moc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = o40.f(xxaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = o40.f(xxaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                xxaVar.l(pollVotesAlert$UserCell.r, false);
                vdb vdbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = p0c.t9;
                it8 it8Var2 = pollVotesAlert$UserCell.F;
                pn pnVar = it8.H1;
                xxaVar.i(vdbVar.b(user3, chat3, p0c.u0(i2, it8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    mf0Var.g(chat4, ad0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        mf0Var.g(user4, ad0Var);
                    } else {
                        mf0Var.setImageDrawable(ad0Var);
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
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, (Property<mf0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, it8.H1, 1.0f, 0.0f));
            }
        }
    }
}
