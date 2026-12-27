// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kx8 extends d6 {
    public final /* synthetic */ sx8 a;

    public kx8(sx8 sx8Var) {
        this.a = sx8Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        sx8 sx8Var = this.a;
        boolean[] zArr = sx8Var.x;
        CharSequence[] charSequenceArr = sx8Var.w;
        qx1 qx1Var = sx8Var.f;
        if (i == -1) {
            if (sx8Var.r0(true)) {
                sx8Var.finishFragment();
                return;
            }
            return;
        }
        if (i == 1) {
            int i9 = 0;
            if (sx8Var.h0) {
                CharSequence[] charSequenceArr2 = {na2.n0(sx8Var.I)};
                i6 = ((e) sx8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z = c57.e0(i6).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                int size = Z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = Z.get(i10);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                j8c j8cVar = new j8c();
                tL_messageMediaToDo.todo = j8cVar;
                j8cVar.others_can_append = sx8Var.L;
                j8cVar.others_can_complete = sx8Var.N;
                j8cVar.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Z;
                if (sx8Var.r != null) {
                    int i11 = 0;
                    i7 = 0;
                    while (true) {
                        int[] iArr = sx8Var.r;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        i7 = Math.max(i7, iArr[i11]);
                        i11++;
                    }
                } else {
                    i7 = 0;
                }
                for (int i12 = 0; i12 < charSequenceArr.length; i12++) {
                    if (!TextUtils.isEmpty(na2.n0(charSequenceArr[i12]))) {
                        CharSequence[] charSequenceArr3 = {na2.n0(charSequenceArr[i12])};
                        i8 = ((e) sx8Var).currentAccount;
                        ArrayList<TLRPC.MessageEntity> Z2 = c57.e0(i8).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        int size2 = Z2.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.MessageEntity messageEntity2 = Z2.get(i13);
                            if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                            }
                        }
                        i8c i8cVar = new i8c();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        i8cVar.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        i8cVar.title.entities = Z2;
                        int[] iArr2 = sx8Var.r;
                        if (iArr2 == null || i12 >= iArr2.length) {
                            i7++;
                            i8cVar.id = i7;
                        } else {
                            i8cVar.id = iArr2[i12];
                        }
                        tL_messageMediaToDo.todo.list.add(i8cVar);
                    }
                }
                if (qx1Var.f8()) {
                    dl.J(qx1Var.getParentActivity(), qx1Var.a(), new hk8(this, tL_messageMediaToDo, (byte) 11));
                    return;
                } else {
                    sx8Var.i0.a(tL_messageMediaToDo);
                    sx8Var.finishFragment();
                    return;
                }
            }
            if (sx8Var.P && sx8Var.a.getAlpha() != 1.0f) {
                int i14 = 0;
                while (i9 < zArr.length) {
                    if (!TextUtils.isEmpty(na2.n0(charSequenceArr[i9])) && zArr[i9]) {
                        i14++;
                    }
                    i9++;
                }
                if (i14 <= 0) {
                    for (int i15 = sx8Var.r0; i15 < sx8Var.r0 + sx8Var.H; i15++) {
                        qo9 N = sx8Var.c.N(i15);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof vx8) {
                                vx8 vx8Var = (vx8) view;
                                if (vx8Var.getTop() > an.M(40.0f)) {
                                    sx8Var.h.c(vx8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            CharSequence[] charSequenceArr4 = {na2.n0(sx8Var.I)};
            i2 = ((e) sx8Var).currentAccount;
            ArrayList<TLRPC.MessageEntity> Z3 = c57.e0(i2).Z(charSequenceArr4, true, true);
            CharSequence charSequence3 = charSequenceArr4[0];
            int size3 = Z3.size();
            for (int i16 = 0; i16 < size3; i16++) {
                TLRPC.MessageEntity messageEntity3 = Z3.get(i16);
                if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                    messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                }
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
            TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
            tL_messageMediaPoll.poll = tL_poll;
            tL_poll.multiple_choice = sx8Var.O;
            tL_poll.quiz = sx8Var.P;
            tL_poll.public_voters = !sx8Var.K;
            tL_poll.question = new TLRPC.TL_textWithEntities();
            tL_messageMediaPoll.poll.question.text = charSequence3.toString();
            tL_messageMediaPoll.poll.question.entities = Z3;
            ArrayList arrayList = new ArrayList(sx8Var.n);
            int i17 = 0;
            while (i17 < charSequenceArr.length) {
                if (TextUtils.isEmpty(na2.n0(charSequenceArr[i17]))) {
                    i5 = i9;
                } else {
                    CharSequence[] charSequenceArr5 = new CharSequence[1];
                    charSequenceArr5[i9] = na2.n0(charSequenceArr[i17]);
                    i4 = ((e) sx8Var).currentAccount;
                    ArrayList<TLRPC.MessageEntity> Z4 = c57.e0(i4).Z(charSequenceArr5, true, true);
                    CharSequence charSequence4 = charSequenceArr5[i9];
                    int size4 = Z4.size();
                    int i18 = i9;
                    while (i18 < size4) {
                        TLRPC.MessageEntity messageEntity4 = Z4.get(i18);
                        int i19 = i9;
                        if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                            messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                        }
                        i18++;
                        i9 = i19;
                    }
                    i5 = i9;
                    TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_pollAnswer.text = tL_textWithEntities2;
                    tL_textWithEntities2.text = charSequence4.toString();
                    tL_pollAnswer.text.entities = Z4;
                    byte[] bArr = new byte[1];
                    tL_pollAnswer.option = bArr;
                    bArr[i5] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                    if ((sx8Var.O || sx8Var.P) && zArr[i17]) {
                        arrayList.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                    }
                    tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                }
                i17++;
                i9 = i5;
            }
            int i20 = i9;
            tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
            CharSequence n0 = na2.n0(sx8Var.J);
            if (n0 != null) {
                tL_messageMediaPoll.results.solution = n0.toString();
                CharSequence[] charSequenceArr6 = new CharSequence[1];
                charSequenceArr6[i20] = n0;
                i3 = ((e) sx8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z5 = c57.e0(i3).Z(charSequenceArr6, true, true);
                if (Z5 != null && !Z5.isEmpty()) {
                    tL_messageMediaPoll.results.solution_entities = Z5;
                }
                if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                    tL_messageMediaPoll.results.flags |= 16;
                }
            }
            if (qx1Var.f8()) {
                dl.J(qx1Var.getParentActivity(), qx1Var.a(), new hk8(this, tL_messageMediaPoll, arrayList));
            } else {
                sx8Var.i0.a(tL_messageMediaPoll);
                sx8Var.finishFragment();
            }
        }
    }
}
