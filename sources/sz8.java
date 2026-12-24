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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sz8 extends po9 {
    public final Context r;
    public final /* synthetic */ wz8 s;

    public sz8(wz8 wz8Var, Context context) {
        this.s = wz8Var;
        this.r = context;
    }

    @Override // co9
    public final String F(int i) {
        return null;
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // po9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        vz8 vz8Var = (vz8) this.s.v1.get(i - 1);
        int b = vz8Var.b() + 1;
        if (TextUtils.isEmpty(vz8Var.c) && !vz8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // po9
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
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((vz8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(km3.n(((TLRPC.MessagePeerVote) ((vz8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // po9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((vz8) this.s.v1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // po9
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override // po9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wz8 wz8Var = this.s;
        TLRPC.Poll poll = wz8Var.r1;
        fi7 fi7Var = wz8Var.q1;
        if (view == null) {
            view = new rz8(this, this.r);
        }
        uz8 uz8Var = (uz8) view;
        if (i == 0) {
            uz8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        vz8 vz8Var = (vz8) wz8Var.v1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, vz8Var.d) && ((tz8) wz8Var.u1.get(vz8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (fi7Var != null && fi7Var.M2 && (message = fi7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= fi7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fi7Var.k.translatedPoll.b.get(i2);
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
                uz8Var.a(str, arrayList, wz8Var.A0(vz8Var.d), vz8Var.a, vz8Var.a(), false);
                uz8Var.setTag(R.id.object_tag, vz8Var);
                return view;
            }
        }
        return view;
    }

    @Override // po9
    public final boolean V(int i, int i2, vp9 vp9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.y1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // po9
    public final void W(int i, int i2, vp9 vp9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wz8 wz8Var = this.s;
        TLRPC.Poll poll = wz8Var.r1;
        ArrayList arrayList2 = wz8Var.v1;
        fi7 fi7Var = wz8Var.q1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                vz8 vz8Var = (vz8) arrayList2.get(i - 1);
                ((c5c) view).o(R.drawable.arrow_more, xo6.G(vz8Var.a - vz8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        uz8 uz8Var = (uz8) view;
        vz8 vz8Var2 = (vz8) arrayList2.get(i - 1);
        ArrayList arrayList3 = vz8Var2.b;
        byte[] bArr = vz8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((tz8) wz8Var.u1.get(vz8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (fi7Var != null && fi7Var.M2 && (message = fi7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= fi7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fi7Var.k.translatedPoll.b.get(i4);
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
                uz8Var.a(str, arrayList, wz8Var.A0(bArr), vz8Var2.a, vz8Var2.a(), false);
                uz8Var.setTag(R.id.object_tag, vz8Var2);
                return;
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        wz8 wz8Var = this.s;
        View view2 = wz8Var.w1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(wz8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            c5c c5cVar = new c5c(23, context, true);
            c5cVar.setOffsetFromImage(65);
            n9c.h(l8c.b5, wz8Var.K0, c5cVar);
            c5cVar.g(l8c.H6, l8c.k6);
            view = c5cVar;
        } else {
            View rz8Var = new rz8(this, context);
            rz8Var.setTag(-33024);
            view = rz8Var;
        }
        return new eo9(view);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            int b = vp9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) vp9Var.a;
            wz8 wz8Var = this.s;
            vz8 vz8Var = (vz8) wz8Var.v1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) vz8Var.b.get(Q);
            TLObject e2 = pq7.v1(wz8Var.a).e2(km3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == vz8Var.b() - 1 && TextUtils.isEmpty(vz8Var.c) && !vz8Var.e) ? false : true;
            yg0 yg0Var = pollVotesAlert$UserCell.a;
            p5b p5bVar = pollVotesAlert$UserCell.b;
            if (e2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) e2;
                pollVotesAlert$UserCell.n = null;
            } else if (e2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) e2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(xo6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(xo6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = e2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (e2 == null) {
                p5bVar.l("", false);
                yg0Var.setImageDrawable(null);
            } else {
                le0 le0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    le0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = uwc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = y50.f(p5bVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = y50.f(p5bVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                p5bVar.l(pollVotesAlert$UserCell.r, false);
                rlb rlbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = l8c.t9;
                wz8 wz8Var2 = pollVotesAlert$UserCell.I;
                ro roVar = wz8.K1;
                p5bVar.i(rlbVar.b(user3, chat3, l8c.u0(i2, wz8Var2.K0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    yg0Var.g(chat4, le0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        yg0Var.g(user4, le0Var);
                    } else {
                        yg0Var.setImageDrawable(le0Var);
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
                arrayList.add(ObjectAnimator.ofFloat(yg0Var, (Property<yg0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, wz8.K1, 1.0f, 0.0f));
            }
        }
    }
}
