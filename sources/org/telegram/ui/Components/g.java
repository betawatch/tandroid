package org.telegram.ui.Components;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g implements Runnable {
    public final /* synthetic */ ChatActivityEnterView a;

    public g(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x013f, code lost:
    
        if (r10 != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0148, code lost:
    
        org.telegram.ui.Dictation.DictationAsr.u(r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0146, code lost:
    
        if (rp3.b() != false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u87 threadMessage;
        oo3 d0;
        boolean z;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.a;
        a aVar = chatActivityEnterView.a1;
        Activity activity = chatActivityEnterView.D3;
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var == null || activity == null) {
            return;
        }
        a02Var.q();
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
                    chatActivityEnterView.O3.H1(0, 0, 0, 0L, 0L, true);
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
                    g02 g02Var = chatActivityEnterView.Z0;
                    if (g02Var != null) {
                        g02Var.a = false;
                        g02Var.d = 0L;
                        g02Var.e = 0L;
                        g02Var.h = 0L;
                        g02Var.n = 0L;
                        g02Var.b = false;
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
                activity.requestPermissions(strArr, es7.f2);
                return;
            }
            i = 1;
            String[] strArr2 = new String[i];
            if (!z2) {
            }
            activity.requestPermissions(strArr2, es7.f2);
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
            chatActivityEnterView.C2(0, true);
            chatActivityEnterView.m0();
            ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
            if (recordCircle2 != null) {
                recordCircle2.J = true;
            }
            c02 c02Var = chatActivityEnterView.a2;
            if (c02Var != null) {
                c02Var.e = false;
            }
            aVar.getParent().requestDisallowInterceptTouchEvent(true);
            chatActivityEnterView.C0().M(true);
            return;
        }
        chatActivityEnterView.O3.z0(1);
        if (DictationAsr.K() && (d0 = DictationAsr.d0(jp3.d(chatActivityEnterView.getContext(), chatActivityEnterView.R, chatActivityEnterView.F3))) != null) {
            mo3 mo3Var = (mo3) d0.b;
            if (DictationAsr.z(mo3Var) || !DictationAsr.y()) {
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences e1 = ah7.e1();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(mo3Var.a);
                boolean z4 = currentTimeMillis - e1.getLong(sb.toString(), 0L) > 86400000;
                if (DictationAsr.z(mo3Var)) {
                    if (!mo3Var.i) {
                        mo3Var.i = true;
                        DictationAsr.e.execute(new io3(mo3Var, (byte) 0));
                    }
                }
            }
            Context context = chatActivityEnterView.getContext();
            ExecutorService executorService = DictationLid.a;
            if (DictationAsr.y()) {
                mo3[] T = DictationAsr.T();
                int length = T.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    mo3 mo3Var2 = T[i2];
                    if (DictationAsr.z(mo3Var2) && DictationAsr.G(mo3Var2)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                DictationLid.a(context, z, true);
            }
        }
        chatActivityEnterView.s3 = -1.0f;
        a02 a02Var2 = chatActivityEnterView.O3;
        TL_stories.StoryItem E0 = a02Var2 != null ? a02Var2.E0() : null;
        MediaController z5 = MediaController.z();
        int i3 = chatActivityEnterView.R;
        long j = chatActivityEnterView.F3;
        u87 u87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        int i4 = chatActivityEnterView.v3;
        cw1 cw1Var = chatActivityEnterView.E3;
        z5.B0(i3, j, u87Var, threadMessage, E0, i4, true, cw1Var != null ? cw1Var.X6() : null, chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
        chatActivityEnterView.u3 = true;
        chatActivityEnterView.C2(0, true);
        g02 g02Var2 = chatActivityEnterView.Z0;
        if (g02Var2 != null) {
            g02Var2.a(0L);
        }
        c02 c02Var2 = chatActivityEnterView.a2;
        if (c02Var2 != null) {
            c02Var2.e = false;
        }
        aVar.getParent().requestDisallowInterceptTouchEvent(true);
        ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.C2;
        if (recordCircle3 != null) {
            recordCircle3.I = 1.0f;
            recordCircle3.J = true;
        }
    }
}
