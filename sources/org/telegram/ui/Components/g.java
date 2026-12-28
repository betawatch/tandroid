package org.telegram.ui.Components;

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g implements Runnable {
    public final /* synthetic */ ChatActivityEnterView a;

    public g(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        if (r5 != false) goto L38;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xa7 threadMessage;
        ChatActivityEnterView chatActivityEnterView = this.a;
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var == null || chatActivityEnterView.G3 == null) {
            return;
        }
        yz1Var.l();
        ChatActivityEnterView chatActivityEnterView2 = this.a;
        chatActivityEnterView2.A4 = true;
        chatActivityEnterView2.z4 = false;
        ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView2.c2;
        if (slideTextView != null) {
            slideTextView.setAlpha(1.0f);
            this.a.c2.setTranslationY(0.0f);
        }
        ChatActivityEnterView chatActivityEnterView3 = this.a;
        chatActivityEnterView3.U3 = null;
        chatActivityEnterView3.T3 = null;
        boolean z = chatActivityEnterView3.g1;
        Activity activity = chatActivityEnterView3.G3;
        if (z) {
            boolean z2 = activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
            boolean z3 = this.a.G3.checkSelfPermission("android.permission.CAMERA") == 0;
            int i = 2;
            if (z2) {
                if (z3) {
                    this.a.g3(false);
                    this.a.R3.h1(0, 0, 0, 0L, 0L, true);
                    ChatActivityEnterView chatActivityEnterView4 = this.a;
                    if (chatActivityEnterView4.x3) {
                        return;
                    }
                    chatActivityEnterView4.x3 = true;
                    if (chatActivityEnterView4.u7 == 3) {
                        chatActivityEnterView4.u7 = (byte) 2;
                    }
                    chatActivityEnterView4.K2(0, true);
                    ChatActivityEnterView chatActivityEnterView5 = this.a;
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView5.F2;
                    if (recordCircle != null) {
                        boolean o3 = chatActivityEnterView5.o3();
                        recordCircle.L = o3 ? 1.0f : 0.5f;
                        recordCircle.M = o3;
                    }
                    h02 h02Var = this.a.c1;
                    if (h02Var != null) {
                        h02Var.a = false;
                        h02Var.d = 0L;
                        h02Var.e = 0L;
                        h02Var.h = 0L;
                        h02Var.n = 0L;
                        h02Var.b = false;
                        return;
                    }
                    return;
                }
            }
            i = 1;
            String[] strArr = new String[i];
            if (z2) {
                strArr[0] = "android.permission.CAMERA";
            } else if (z3) {
                strArr[0] = "android.permission.RECORD_AUDIO";
            } else {
                strArr[0] = "android.permission.RECORD_AUDIO";
                strArr[1] = "android.permission.CAMERA";
            }
            this.a.G3.requestPermissions(strArr, yv7.f2);
            return;
        }
        int checkSelfPermission = activity.checkSelfPermission("android.permission.RECORD_AUDIO");
        ChatActivityEnterView chatActivityEnterView6 = this.a;
        if (checkSelfPermission != 0) {
            chatActivityEnterView6.G3.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
            return;
        }
        if (chatActivityEnterView6.o1) {
            chatActivityEnterView6.s0(false, false);
            chatActivityEnterView6.v3 = -1.0f;
            chatActivityEnterView6.x3 = true;
            chatActivityEnterView6.K2(0, true);
            chatActivityEnterView6.o0();
            ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView6.F2;
            if (recordCircle2 != null) {
                recordCircle2.M = true;
            }
            d02 d02Var = chatActivityEnterView6.d2;
            if (d02Var != null) {
                d02Var.e = false;
            }
            chatActivityEnterView6.d1.getParent().requestDisallowInterceptTouchEvent(true);
            chatActivityEnterView6.F0().L(true);
            return;
        }
        chatActivityEnterView6.R3.a0(1);
        Context context = this.a.getContext();
        ChatActivityEnterView chatActivityEnterView7 = this.a;
        Utilities.e.b(new gz1((Object) context, chatActivityEnterView7.U, chatActivityEnterView7.I3, (byte) 0));
        ChatActivityEnterView chatActivityEnterView8 = this.a;
        chatActivityEnterView8.v3 = -1.0f;
        yz1 yz1Var2 = chatActivityEnterView8.R3;
        TL_stories.StoryItem j0 = yz1Var2 != null ? yz1Var2.j0() : null;
        MediaController x = MediaController.x();
        ChatActivityEnterView chatActivityEnterView9 = this.a;
        int i2 = chatActivityEnterView9.U;
        long j = chatActivityEnterView9.I3;
        xa7 xa7Var = chatActivityEnterView9.L3;
        threadMessage = chatActivityEnterView9.getThreadMessage();
        ChatActivityEnterView chatActivityEnterView10 = this.a;
        int i3 = chatActivityEnterView10.y3;
        yv1 yv1Var = chatActivityEnterView10.H3;
        x.w0(i2, j, xa7Var, threadMessage, j0, i3, true, yv1Var != null ? yv1Var.h7() : null, this.a.getSendMonoForumPeerId(), this.a.getSendMessageSuggestionParams());
        ChatActivityEnterView chatActivityEnterView11 = this.a;
        chatActivityEnterView11.x3 = true;
        chatActivityEnterView11.K2(0, true);
        h02 h02Var2 = this.a.c1;
        if (h02Var2 != null) {
            h02Var2.b(0L);
        }
        ChatActivityEnterView chatActivityEnterView12 = this.a;
        d02 d02Var2 = chatActivityEnterView12.d2;
        if (d02Var2 != null) {
            d02Var2.e = false;
        }
        chatActivityEnterView12.d1.getParent().requestDisallowInterceptTouchEvent(true);
        ChatActivityEnterView.RecordCircle recordCircle3 = this.a.F2;
        if (recordCircle3 != null) {
            recordCircle3.L = 1.0f;
            recordCircle3.M = true;
        }
    }
}
