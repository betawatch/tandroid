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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ny8 extends kn9 {
    public final Context r;
    public final /* synthetic */ sy8 s;

    public ny8(sy8 sy8Var, Context context) {
        this.s = sy8Var;
        this.r = context;
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ry8 ry8Var = (ry8) this.s.v1.get(i - 1);
        int b = ry8Var.b() + 1;
        if (TextUtils.isEmpty(ry8Var.c) && !ry8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // kn9
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.v1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((ry8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(cm3.n(((TLRPC.MessagePeerVote) ((ry8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // kn9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((ry8) this.s.v1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // kn9
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override // kn9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        sy8 sy8Var = this.s;
        TLRPC.Poll poll = sy8Var.r1;
        hh7 hh7Var = sy8Var.q1;
        if (view == null) {
            view = new my8(this, this.r);
        }
        qy8 qy8Var = (qy8) view;
        if (i == 0) {
            qy8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ry8 ry8Var = (ry8) sy8Var.v1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ry8Var.d) && ((oy8) sy8Var.u1.get(ry8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (hh7Var != null && hh7Var.M2 && (message = hh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= hh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) hh7Var.k.translatedPoll.b.get(i2);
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
                qy8Var.a(str, arrayList, sy8Var.A0(ry8Var.d), ry8Var.a, ry8Var.a(), false);
                qy8Var.setTag(R.id.object_tag, ry8Var);
                return view;
            }
        }
        return view;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.y1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        sy8 sy8Var = this.s;
        TLRPC.Poll poll = sy8Var.r1;
        ArrayList arrayList2 = sy8Var.v1;
        hh7 hh7Var = sy8Var.q1;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ry8 ry8Var = (ry8) arrayList2.get(i - 1);
                ((ymd) view).o(R.drawable.arrow_more, oo6.G(ry8Var.a - ry8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        qy8 qy8Var = (qy8) view;
        ry8 ry8Var2 = (ry8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ry8Var2.b;
        byte[] bArr = ry8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((oy8) sy8Var.u1.get(ry8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (hh7Var != null && hh7Var.M2 && (message = hh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= hh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) hh7Var.k.translatedPoll.b.get(i4);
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
                qy8Var.a(str, arrayList, sy8Var.A0(bArr), ry8Var2.a, ry8Var2.a(), false);
                qy8Var.setTag(R.id.object_tag, ry8Var2);
                return;
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        sy8 sy8Var = this.s;
        View view2 = sy8Var.w1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(sy8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            ymd ymdVar = new ymd(23, context, true);
            ymdVar.setOffsetFromImage(65);
            hrd.h(fqd.b5, sy8Var.K0, ymdVar);
            ymdVar.g(fqd.H6, fqd.k6);
            view = ymdVar;
        } else {
            View my8Var = new my8(this, context);
            my8Var.setTag(-33024);
            view = my8Var;
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        if (qo9Var.f == 0) {
            int b = qo9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) qo9Var.a;
            sy8 sy8Var = this.s;
            ry8 ry8Var = (ry8) sy8Var.v1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ry8Var.b.get(Q);
            TLObject f2 = wp7.w1(sy8Var.a).f2(cm3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == ry8Var.b() - 1 && TextUtils.isEmpty(ry8Var.c) && !ry8Var.e) ? false : true;
            vg0 vg0Var = pollVotesAlert$UserCell.a;
            j4b j4bVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(oo6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(oo6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = f2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                j4bVar.l("", false);
                vg0Var.setImageDrawable(null);
            } else {
                je0 je0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    je0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        je0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = nee.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = w50.f(j4bVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = w50.f(j4bVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                j4bVar.l(pollVotesAlert$UserCell.r, false);
                lkb lkbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = fqd.t9;
                sy8 sy8Var2 = pollVotesAlert$UserCell.I;
                po poVar = sy8.K1;
                j4bVar.i(lkbVar.b(user3, chat3, fqd.u0(i2, sy8Var2.K0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    vg0Var.g(chat4, je0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        vg0Var.g(user4, je0Var);
                    } else {
                        vg0Var.setImageDrawable(je0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList == null) {
                if (pollVotesAlert$UserCell.x) {
                    return;
                }
                pollVotesAlert$UserCell.y = 0.0f;
            } else {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(vg0Var, (Property<vg0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, sy8.K1, 1.0f, 0.0f));
            }
        }
    }
}
