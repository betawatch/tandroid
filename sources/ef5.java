// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ef5 extends LinearLayout implements VoIPService.StateListener, ut7 {
    public boolean E;
    public float F;
    public float G;
    public TextView a;
    public TextView b;
    public juc c;
    public juc d;
    public gf0 e;
    public RectF f;
    public Paint h;
    public LinearGradient n;
    public byte r;
    public float s;
    public float w;
    public boolean x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(float f, float f2, int i) {
        this.r = i;
        this.s = f;
        this.w = f2;
        invalidate();
        this.x = true;
    }

    public final void b(boolean z) {
        VoIPService sharedInstance;
        boolean z2;
        juc jucVar = this.d;
        juc jucVar2 = this.c;
        if (jucVar2 == null || jucVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        boolean isBluetoothOn = sharedInstance.isBluetoothOn();
        boolean z3 = !isBluetoothOn && sharedInstance.isSpeakerphoneOn();
        jucVar2.b(z3, z);
        if (isBluetoothOn) {
            z2 = z;
            jucVar2.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, fg6.M0(2131743097, null), false, z2);
        } else {
            z2 = z;
            if (z3) {
                jucVar2.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, fg6.M0(2131742833, null), false, z2);
            } else if (sharedInstance.isHeadsetPlugged()) {
                jucVar2.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, fg6.M0(2131743095, null), false, z2);
            } else {
                jucVar2.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, fg6.M0(2131742833, null), false, z2);
            }
        }
        if (sharedInstance.mutedByAdmin()) {
            jucVar.c(R.drawable.calls_unmute, -1, qo2.o(-1, 76), 0.1f, true, fg6.M0(2131742885, null), true, z2);
        } else {
            jucVar.c(R.drawable.calls_unmute, -1, qo2.o(-1, (int) ((sharedInstance.isMicMute() ? 0.3f : 0.15f) * 255.0f)), 0.1f, true, fg6.M0(sharedInstance.isMicMute() ? 2131742824 : 2131742887, null), sharedInstance.isMicMute(), z2);
        }
        invalidate();
    }

    public final void c() {
        TextView textView = this.b;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null) {
            return;
        }
        int callState = sharedInstance.getCallState();
        if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
            textView.setText(fg6.M0(2131742986, "VoipGroupConnecting"));
        } else {
            TLRPC.GroupCall groupCall = sharedInstance.groupCall.b;
            textView.setText(fg6.G(groupCall.participants_count, groupCall.rtmp_stream ? "ViewersWatching" : "Participants", new Object[0]));
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean mutedByAdmin;
        if (i == yt7.x2) {
            c();
            if (VoIPService.getSharedInstance() == null || (mutedByAdmin = VoIPService.getSharedInstance().mutedByAdmin()) == this.E) {
                return;
            }
            this.E = mutedByAdmin;
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String str;
        qe2 qe2Var;
        int i = this.y;
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null) {
            uc0 uc0Var = new uc0((nvb) null);
            TLRPC.Chat chat = sharedInstance.getChat();
            uc0Var.h(svb.x0(null, svb.p8[uc0.d(chat != null ? chat.id : 0L)], false), svb.x0(null, svb.q8[uc0.d(chat != null ? chat.id : 0L)], false));
            uc0Var.p(chat);
            if (chat != null) {
                this.e.n(sr5.e(chat.photo.photo_small), "50_50", uc0Var, null);
            }
            if (!sharedInstance.isConference() || (qe2Var = sharedInstance.groupCall) == null) {
                str = !TextUtils.isEmpty(sharedInstance.groupCall.b.title) ? sharedInstance.groupCall.b.title : chat != null ? chat.title : "";
            } else if (qe2Var.e.size() == 1) {
                str = fg6.M0(2131751781, null);
            } else {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(ai3.s(ai3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                }
                if (sharedInstance.groupCall.e.size() > 3) {
                    sb.append(" ");
                    sb.append(fg6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                }
                str = sb.toString();
            }
            if (str != null) {
                str = str.replace("\n", " ").replaceAll(" +", " ").trim();
            }
            this.a.setText(str);
            c();
            sharedInstance.registerStateListener(this);
            if (VoIPService.getSharedInstance() != null) {
                this.E = VoIPService.getSharedInstance().mutedByAdmin();
            }
            this.G = this.E ? 1.0f : 0.0f;
            this.F = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute() || this.E) ? 1.0f : 0.0f;
        }
        yt7.f(i).b(this, yt7.x2);
        b(false);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        yt7.f(this.y).n(this, yt7.x2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float translationX;
        float measuredHeight;
        Paint paint = this.h;
        RectF rectF = this.f;
        boolean z = VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute() || this.E;
        float f = this.F;
        if (z) {
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                this.F = f2;
                if (f2 >= 1.0f) {
                    this.F = 1.0f;
                }
                this.x = true;
                invalidate();
            }
        } else if (f != 0.0f) {
            float f3 = f - 0.10666667f;
            this.F = f3;
            if (f3 < 0.0f) {
                this.F = 0.0f;
            }
            this.x = true;
            invalidate();
        }
        boolean z2 = this.E;
        float f4 = this.G;
        if (z2) {
            if (f4 != 1.0f) {
                float f5 = f4 + 0.10666667f;
                this.G = f5;
                if (f5 >= 1.0f) {
                    this.G = 1.0f;
                }
                this.x = true;
                invalidate();
            }
        } else if (f4 != 0.0f) {
            float f6 = f4 - 0.10666667f;
            this.G = f6;
            if (f6 < 0.0f) {
                this.G = 0.0f;
            }
            this.x = true;
            invalidate();
        }
        if (this.x) {
            int f7 = qo2.f(1.0f - this.F, svb.x0(null, svb.Rh, false), svb.x0(null, svb.Th, false));
            int f8 = qo2.f(1.0f - this.F, svb.x0(null, svb.Sh, false), svb.x0(null, svb.Uh, false));
            int f9 = qo2.f(this.G, f7, svb.x0(null, svb.Vh, false));
            int f10 = qo2.f(this.G, f8, svb.x0(null, svb.Wh, false));
            this.x = false;
            byte b = this.r;
            if (b == 0) {
                this.n = new LinearGradient(-ul.M(60.0f), this.w - getTranslationY(), getMeasuredWidth(), getMeasuredHeight() / 2.0f, new int[]{f9, f10}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (b == 1) {
                this.n = new LinearGradient(0.0f, getMeasuredHeight() / 2.0f, ul.M(60.0f) + getMeasuredWidth(), this.w - getTranslationY(), new int[]{f10, f9}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (b == 2) {
                this.n = new LinearGradient(this.s - getTranslationX(), -ul.M(60.0f), getMeasuredWidth() / 2.0f, getMeasuredHeight(), new int[]{f9, f10}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                this.n = new LinearGradient(getMeasuredWidth() / 2.0f, 0.0f, this.s - getTranslationX(), ul.M(60.0f) + getMeasuredHeight(), new int[]{f10, f9}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        paint.setShader(this.n);
        canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), paint);
        byte b2 = this.r;
        if (b2 == 0) {
            measuredHeight = this.w - getTranslationY();
            translationX = 0.0f;
        } else if (b2 == 1) {
            measuredHeight = this.w - getTranslationY();
            translationX = getMeasuredWidth();
        } else {
            float f11 = this.s;
            if (b2 == 2) {
                translationX = f11 - getTranslationX();
                measuredHeight = 0.0f;
            } else {
                translationX = f11 - getTranslationX();
                measuredHeight = getMeasuredHeight();
            }
        }
        setPivotX(translationX);
        setPivotY(measuredHeight);
        canvas.save();
        byte b3 = this.r;
        if (b3 == 0) {
            canvas.clipRect(translationX - ul.M(15.0f), measuredHeight - ul.M(15.0f), translationX, ul.M(15.0f) + measuredHeight);
            canvas.translate(ul.M(3.0f), 0.0f);
            canvas.rotate(45.0f, translationX, measuredHeight);
        } else if (b3 == 1) {
            canvas.clipRect(translationX, measuredHeight - ul.M(15.0f), ul.M(15.0f) + translationX, ul.M(15.0f) + measuredHeight);
            canvas.translate(-ul.M(3.0f), 0.0f);
            canvas.rotate(45.0f, translationX, measuredHeight);
        } else if (b3 == 2) {
            canvas.clipRect(translationX - ul.M(15.0f), measuredHeight - ul.M(15.0f), ul.M(15.0f) + translationX, measuredHeight);
            canvas.rotate(45.0f, translationX, measuredHeight);
            canvas.translate(0.0f, ul.M(3.0f));
        } else {
            canvas.clipRect(translationX - ul.M(15.0f), measuredHeight, ul.M(15.0f) + translationX, ul.M(15.0f) + measuredHeight);
            canvas.rotate(45.0f, translationX, measuredHeight);
            canvas.translate(0.0f, -ul.M(3.0f));
        }
        rectF.set(translationX - ul.M(10.0f), measuredHeight - ul.M(10.0f), translationX + ul.M(10.0f), measuredHeight + ul.M(10.0f));
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(230.0f), TLObject.FLAG_30), i2);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        c();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
