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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g implements Runnable {
    public final /* synthetic */ ChatActivityEnterView a;

    public g(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0166, code lost:
    
        if (rq3.b() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fc7 threadMessage;
        ue3 w0;
        boolean z;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.a;
        a aVar = chatActivityEnterView.a1;
        Activity activity = chatActivityEnterView.D3;
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var == null || activity == null) {
            return;
        }
        xz1Var.p();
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
                    chatActivityEnterView.O3.u1(0, 0, 0, 0L, 0L, true);
                    if (chatActivityEnterView.u3) {
                        return;
                    }
                    chatActivityEnterView.u3 = true;
                    chatActivityEnterView.C2(0, true);
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                    if (recordCircle != null) {
                        recordCircle.I = 0.5f;
                        recordCircle.J = false;
                    }
                    e02 e02Var = chatActivityEnterView.Z0;
                    if (e02Var != null) {
                        e02Var.a = false;
                        e02Var.d = 0L;
                        e02Var.e = 0L;
                        e02Var.h = 0L;
                        e02Var.n = 0L;
                        e02Var.b = false;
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
                activity.requestPermissions(strArr, xw7.f2);
                return;
            }
            i = 1;
            String[] strArr2 = new String[i];
            if (!z2) {
            }
            activity.requestPermissions(strArr2, xw7.f2);
            return;
        }
        if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
            return;
        }
        if (chatActivityEnterView.l1) {
            chatActivityEnterView.r0(false, false);
            chatActivityEnterView.s3 = -1.0f;
            chatActivityEnterView.u3 = true;
            chatActivityEnterView.C2(0, true);
            chatActivityEnterView.m0();
            ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
            if (recordCircle2 != null) {
                recordCircle2.J = true;
            }
            zz1 zz1Var = chatActivityEnterView.a2;
            if (zz1Var != null) {
                zz1Var.e = false;
            }
            aVar.getParent().requestDisallowInterceptTouchEvent(true);
            chatActivityEnterView.D0().M(true);
            return;
        }
        chatActivityEnterView.O3.j0(1);
        if (DictationAsr.a0() && (w0 = DictationAsr.w0(iq3.f(chatActivityEnterView.getContext(), chatActivityEnterView.R, chatActivityEnterView.F3))) != null) {
            np3 np3Var = (np3) w0.b;
            if (DictationAsr.N(np3Var) || !DictationAsr.M()) {
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences e1 = pk7.e1();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(np3Var.a);
                boolean z4 = currentTimeMillis - e1.getLong(sb.toString(), 0L) > 86400000;
                if (DictationAsr.N(np3Var)) {
                    if (!np3Var.l) {
                        np3Var.l = true;
                        DictationAsr.e.execute(new xo3(np3Var, (byte) 1));
                    }
                    if (!z4) {
                        if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && rq3.b()) {
                            DictationAsr.H(false);
                        }
                    }
                    DictationAsr.F(np3Var, false);
                }
            }
            Context context = chatActivityEnterView.getContext();
            ExecutorService executorService = DictationLid.a;
            if (DictationAsr.R()) {
                np3[] k0 = DictationAsr.k0();
                int length = k0.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    np3 np3Var2 = k0[i2];
                    if (DictationAsr.N(np3Var2) && DictationAsr.V(np3Var2)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                DictationLid.a(context, z, true);
            }
        }
        chatActivityEnterView.s3 = -1.0f;
        xz1 xz1Var2 = chatActivityEnterView.O3;
        TL_stories.StoryItem o0 = xz1Var2 != null ? xz1Var2.o0() : null;
        MediaController y = MediaController.y();
        int i3 = chatActivityEnterView.R;
        long j = chatActivityEnterView.F3;
        fc7 fc7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        int i4 = chatActivityEnterView.v3;
        zv1 zv1Var = chatActivityEnterView.E3;
        y.w0(i3, j, fc7Var, threadMessage, o0, i4, true, zv1Var != null ? zv1Var.W6() : null, chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
        chatActivityEnterView.u3 = true;
        chatActivityEnterView.C2(0, true);
        e02 e02Var2 = chatActivityEnterView.Z0;
        if (e02Var2 != null) {
            e02Var2.a(0L);
        }
        zz1 zz1Var2 = chatActivityEnterView.a2;
        if (zz1Var2 != null) {
            zz1Var2.e = false;
        }
        aVar.getParent().requestDisallowInterceptTouchEvent(true);
        ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.C2;
        if (recordCircle3 != null) {
            recordCircle3.I = 1.0f;
            recordCircle3.J = true;
        }
    }
}
