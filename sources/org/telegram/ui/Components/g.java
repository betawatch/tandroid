package org.telegram.ui.Components;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g implements Runnable {
    public final /* synthetic */ ChatActivityEnterView a;

    public g(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0166, code lost:
    
        if (lq3.b() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xa7 threadMessage;
        jp3 i0;
        boolean z;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.a;
        a aVar = chatActivityEnterView.a1;
        Activity activity = chatActivityEnterView.D3;
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var == null || activity == null) {
            return;
        }
        e02Var.l();
        chatActivityEnterView.x4 = true;
        chatActivityEnterView.w4 = false;
        ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.Z1;
        if (slideTextView != null) {
            slideTextView.setAlpha(1.0f);
            chatActivityEnterView.Z1.setTranslationY(0.0f);
        }
        chatActivityEnterView.R3 = null;
        chatActivityEnterView.Q3 = null;
        if (chatActivityEnterView.d1) {
            boolean z2 = activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
            boolean z3 = activity.checkSelfPermission("android.permission.CAMERA") == 0;
            if (z2) {
                if (z3) {
                    chatActivityEnterView.O3.r1(0, 0, 0, 0L, 0L, true);
                    if (chatActivityEnterView.u3) {
                        return;
                    }
                    chatActivityEnterView.u3 = true;
                    chatActivityEnterView.B2(0, true);
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                    if (recordCircle != null) {
                        recordCircle.I = 0.5f;
                        recordCircle.J = false;
                    }
                    l02 l02Var = chatActivityEnterView.Z0;
                    if (l02Var != null) {
                        l02Var.a = false;
                        l02Var.d = 0L;
                        l02Var.e = 0L;
                        l02Var.h = 0L;
                        l02Var.n = 0L;
                        l02Var.b = false;
                        return;
                    }
                    return;
                }
            } else if (!z3) {
                i = 2;
                String[] strArr = new String[i];
                if (!z2) {
                    strArr[0] = "android.permission.CAMERA";
                } else if (z3) {
                    strArr[0] = "android.permission.RECORD_AUDIO";
                } else {
                    strArr[0] = "android.permission.RECORD_AUDIO";
                    strArr[1] = "android.permission.CAMERA";
                }
                activity.requestPermissions(strArr, ov7.f2);
                return;
            }
            i = 1;
            String[] strArr2 = new String[i];
            if (!z2) {
            }
            activity.requestPermissions(strArr2, ov7.f2);
            return;
        }
        if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
            return;
        }
        if (chatActivityEnterView.l1) {
            chatActivityEnterView.q0(false, false);
            chatActivityEnterView.s3 = -1.0f;
            chatActivityEnterView.u3 = true;
            chatActivityEnterView.B2(0, true);
            chatActivityEnterView.m0();
            ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
            if (recordCircle2 != null) {
                recordCircle2.J = true;
            }
            g02 g02Var = chatActivityEnterView.a2;
            if (g02Var != null) {
                g02Var.e = false;
            }
            aVar.getParent().requestDisallowInterceptTouchEvent(true);
            chatActivityEnterView.C0().M(true);
            return;
        }
        chatActivityEnterView.O3.m0(1);
        if (DictationAsr.O() && (i0 = DictationAsr.i0(dq3.d(chatActivityEnterView.getContext(), chatActivityEnterView.R, chatActivityEnterView.F3))) != null) {
            hp3 hp3Var = (hp3) i0.b;
            if (DictationAsr.B(hp3Var) || !DictationAsr.A()) {
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences e1 = ij7.e1();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(hp3Var.a);
                boolean z4 = currentTimeMillis - e1.getLong(sb.toString(), 0L) > 86400000;
                if (DictationAsr.B(hp3Var)) {
                    if (!hp3Var.l) {
                        hp3Var.l = true;
                        DictationAsr.e.execute(new dp3(hp3Var, (byte) 0));
                    }
                    if (!z4) {
                        if (DictationAsr.L() && !new File(DictationAsr.t(), "tinypar.tpar").exists() && lq3.b()) {
                            DictationAsr.x(false);
                        }
                    }
                    DictationAsr.v(hp3Var, false);
                }
            }
            Context context = chatActivityEnterView.getContext();
            ExecutorService executorService = DictationLid.a;
            if (DictationAsr.F()) {
                hp3[] X = DictationAsr.X();
                int length = X.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    hp3 hp3Var2 = X[i2];
                    if (DictationAsr.B(hp3Var2) && DictationAsr.J(hp3Var2)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                DictationLid.a(context, z, true);
            }
        }
        chatActivityEnterView.s3 = -1.0f;
        e02 e02Var2 = chatActivityEnterView.O3;
        TL_stories.StoryItem q0 = e02Var2 != null ? e02Var2.q0() : null;
        MediaController y = MediaController.y();
        int i3 = chatActivityEnterView.R;
        long j = chatActivityEnterView.F3;
        xa7 xa7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        int i4 = chatActivityEnterView.v3;
        gw1 gw1Var = chatActivityEnterView.E3;
        y.w0(i3, j, xa7Var, threadMessage, q0, i4, true, gw1Var != null ? gw1Var.W6() : null, chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
        chatActivityEnterView.u3 = true;
        chatActivityEnterView.B2(0, true);
        l02 l02Var2 = chatActivityEnterView.Z0;
        if (l02Var2 != null) {
            l02Var2.a(0L);
        }
        g02 g02Var2 = chatActivityEnterView.a2;
        if (g02Var2 != null) {
            g02Var2.e = false;
        }
        aVar.getParent().requestDisallowInterceptTouchEvent(true);
        ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.C2;
        if (recordCircle3 != null) {
            recordCircle3.I = 1.0f;
            recordCircle3.J = true;
        }
    }
}
