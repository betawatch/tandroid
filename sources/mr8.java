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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mr8 extends zf9 {
    public final Context r;
    public final /* synthetic */ qr8 s;

    public mr8(qr8 qr8Var, Context context) {
        this.s = qr8Var;
        this.r = context;
    }

    @Override // mf9
    public final String F(int i) {
        return null;
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // zf9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        pr8 pr8Var = (pr8) this.s.s1.get(i - 1);
        int b = pr8Var.b() + 1;
        if (TextUtils.isEmpty(pr8Var.c) && !pr8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // zf9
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
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((pr8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(si3.n(((TLRPC.MessagePeerVote) ((pr8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // zf9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((pr8) this.s.s1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // zf9
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override // zf9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        qr8 qr8Var = this.s;
        TLRPC.Poll poll = qr8Var.o1;
        bb7 bb7Var = qr8Var.n1;
        if (view == null) {
            view = new lr8(this, this.r);
        }
        or8 or8Var = (or8) view;
        if (i == 0) {
            or8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        pr8 pr8Var = (pr8) qr8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, pr8Var.d) && ((nr8) qr8Var.r1.get(pr8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (bb7Var != null && bb7Var.L2 && (message = bb7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= bb7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) bb7Var.k.translatedPoll.b.get(i2);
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
                or8Var.a(str, arrayList, qr8Var.z0(pr8Var.d), pr8Var.a, pr8Var.a(), false);
                or8Var.setTag(R.id.object_tag, pr8Var);
                return view;
            }
        }
        return view;
    }

    @Override // zf9
    public final boolean V(int i, int i2, fh9 fh9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.v1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // zf9
    public final void W(int i, int i2, fh9 fh9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        qr8 qr8Var = this.s;
        TLRPC.Poll poll = qr8Var.o1;
        ArrayList arrayList2 = qr8Var.s1;
        bb7 bb7Var = qr8Var.n1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                pr8 pr8Var = (pr8) arrayList2.get(i - 1);
                ((yub) view).o(R.drawable.arrow_more, ii6.G(pr8Var.a - pr8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        or8 or8Var = (or8) view;
        pr8 pr8Var2 = (pr8) arrayList2.get(i - 1);
        ArrayList arrayList3 = pr8Var2.b;
        byte[] bArr = pr8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((nr8) qr8Var.r1.get(pr8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (bb7Var != null && bb7Var.L2 && (message = bb7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= bb7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) bb7Var.k.translatedPoll.b.get(i4);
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
                or8Var.a(str, arrayList, qr8Var.z0(bArr), pr8Var2.a, pr8Var2.a(), false);
                or8Var.setTag(R.id.object_tag, pr8Var2);
                return;
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        qr8 qr8Var = this.s;
        View view2 = qr8Var.t1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(qr8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            yub yubVar = new yub(23, context, true);
            yubVar.setOffsetFromImage(65);
            gzb.h(eyb.b5, qr8Var.H0, yubVar);
            yubVar.g(eyb.H6, eyb.k6);
            view = yubVar;
        } else {
            View lr8Var = new lr8(this, context);
            lr8Var.setTag(-33024);
            view = lr8Var;
        }
        return new of9(view);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        if (fh9Var.f == 0) {
            int b = fh9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) fh9Var.a;
            qr8 qr8Var = this.s;
            pr8 pr8Var = (pr8) qr8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) pr8Var.b.get(Q);
            TLObject b2 = mj7.s1(qr8Var.a).b2(si3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == pr8Var.b() - 1 && TextUtils.isEmpty(pr8Var.c) && !pr8Var.e) ? false : true;
            mf0 mf0Var = pollVotesAlert$UserCell.a;
            wva wvaVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(ii6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(ii6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = b2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                wvaVar.l("", false);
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
                    String r = tlc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = o40.f(wvaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = o40.f(wvaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                wvaVar.l(pollVotesAlert$UserCell.r, false);
                zbb zbbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = eyb.t9;
                qr8 qr8Var2 = pollVotesAlert$UserCell.F;
                pn pnVar = qr8.H1;
                wvaVar.i(zbbVar.b(user3, chat3, eyb.u0(i2, qr8Var2.H0), false));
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
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(wvaVar, (Property<wva, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, qr8.H1, 1.0f, 0.0f));
            }
        }
    }
}
