package org.telegram.ui.Components;

import android.app.Activity;
import android.content.SharedPreferences;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g implements Runnable {
    public final /* synthetic */ ChatActivityEnterView a;

    public g(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0131, code lost:
    
        if (r10 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        r2 = r0.getContext();
        r10 = org.telegram.ui.Dictation.DictationLid.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0147, code lost:
    
        if (org.telegram.ui.Dictation.DictationAsr.y() == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0149, code lost:
    
        r10 = org.telegram.ui.Dictation.DictationAsr.O();
        r11 = r10.length;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014f, code lost:
    
        if (r12 >= r11) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0151, code lost:
    
        r13 = r10[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0157, code lost:
    
        if (org.telegram.ui.Dictation.DictationAsr.z(r13) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015d, code lost:
    
        if (org.telegram.ui.Dictation.DictationAsr.D(r13) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015f, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0165, code lost:
    
        org.telegram.ui.Dictation.DictationLid.a(r2, r10, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0161, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013a, code lost:
    
        org.telegram.ui.Dictation.DictationAsr.u(r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0138, code lost:
    
        if (wo3.b() != false) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z77 threadMessage;
        un3 Y;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.a;
        a aVar = chatActivityEnterView.a1;
        Activity activity = chatActivityEnterView.D3;
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var == null || activity == null) {
            return;
        }
        mz1Var.r();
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
            boolean z = activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
            boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") == 0;
            if (z) {
                if (z2) {
                    chatActivityEnterView.O3.F1(0, 0, 0, 0L, 0L, true);
                    if (chatActivityEnterView.u3) {
                        return;
                    }
                    chatActivityEnterView.u3 = true;
                    chatActivityEnterView.E2(0, true);
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                    if (recordCircle != null) {
                        recordCircle.I = 0.5f;
                        recordCircle.J = false;
                    }
                    sz1 sz1Var = chatActivityEnterView.Z0;
                    if (sz1Var != null) {
                        sz1Var.a = false;
                        sz1Var.d = 0L;
                        sz1Var.e = 0L;
                        sz1Var.h = 0L;
                        sz1Var.n = 0L;
                        sz1Var.b = false;
                        return;
                    }
                    return;
                }
            } else if (!z2) {
                i = 2;
                String[] strArr = new String[i];
                if (!z) {
                    strArr[0] = "android.permission.CAMERA";
                } else if (z2) {
                    strArr[0] = "android.permission.RECORD_AUDIO";
                } else {
                    strArr[0] = "android.permission.RECORD_AUDIO";
                    strArr[1] = "android.permission.CAMERA";
                }
                activity.requestPermissions(strArr, or7.f2);
                return;
            }
            i = 1;
            String[] strArr2 = new String[i];
            if (!z) {
            }
            activity.requestPermissions(strArr2, or7.f2);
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
            chatActivityEnterView.E2(0, true);
            chatActivityEnterView.m0();
            ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
            if (recordCircle2 != null) {
                recordCircle2.J = true;
            }
            oz1 oz1Var = chatActivityEnterView.a2;
            if (oz1Var != null) {
                oz1Var.e = false;
            }
            aVar.getParent().requestDisallowInterceptTouchEvent(true);
            chatActivityEnterView.D0().M(true);
            return;
        }
        chatActivityEnterView.O3.z0(1);
        if (DictationAsr.G() && (Y = DictationAsr.Y(oo3.c(chatActivityEnterView.getContext(), chatActivityEnterView.F3))) != null) {
            sn3 sn3Var = (sn3) Y.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences e1 = fg7.e1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(sn3Var.a);
            boolean z3 = currentTimeMillis - e1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.z(sn3Var)) {
                if (!sn3Var.i) {
                    sn3Var.i = true;
                    DictationAsr.e.execute(new on3(sn3Var, (byte) 0));
                }
            }
        }
        chatActivityEnterView.s3 = -1.0f;
        mz1 mz1Var2 = chatActivityEnterView.O3;
        TL_stories.StoryItem C0 = mz1Var2 != null ? mz1Var2.C0() : null;
        MediaController z4 = MediaController.z();
        int i2 = chatActivityEnterView.R;
        long j = chatActivityEnterView.F3;
        z77 z77Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        int i3 = chatActivityEnterView.v3;
        ov1 ov1Var = chatActivityEnterView.E3;
        z4.B0(i2, j, z77Var, threadMessage, C0, i3, true, ov1Var != null ? ov1Var.X6() : null, chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
        chatActivityEnterView.u3 = true;
        chatActivityEnterView.E2(0, true);
        sz1 sz1Var2 = chatActivityEnterView.Z0;
        if (sz1Var2 != null) {
            sz1Var2.a(0L);
        }
        oz1 oz1Var2 = chatActivityEnterView.a2;
        if (oz1Var2 != null) {
            oz1Var2.e = false;
        }
        aVar.getParent().requestDisallowInterceptTouchEvent(true);
        ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.C2;
        if (recordCircle3 != null) {
            recordCircle3.I = 1.0f;
            recordCircle3.J = true;
        }
    }
}
