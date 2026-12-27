// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class rg7 extends cb4 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final pg7 I0;
    public hg7 J0;
    public hg7 K0;
    public hg7 L0;
    public hg7 M0;
    public hg7 N0;
    public hg7 O0;
    public hg7 P0;
    public hg7 Q0;
    public final kg7 v0;
    public final lg7 w0;
    public final ArrayList x0;
    public final ch7 y0;
    public boolean z0;

    public rg7(Context context, PointF pointF, ArrayList arrayList, po0 po0Var, boolean z, e30 e30Var) {
        super(context, pointF);
        i35 i35Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = fqd.I.o();
        this.H0 = new SparseIntArray();
        kc8 kc8Var = (kc8) this;
        this.I0 = new pg7(kc8Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            hh7 hh7Var = (hh7) arrayList.get(i);
            TLRPC.Message message2 = hh7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = vqb.C(hh7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = hh7Var.K1;
                hh7 hh7Var2 = new hh7(i3, message, hh7Var.C, wp7.w1(i3).d, wp7.w1(hh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                hh7Var2.Z5();
                this.x0.add(hh7Var2);
            }
            tL_messageService.id = message2.id;
            tL_messageService.from_id = message2.from_id;
            tL_messageService.peer_id = message2.peer_id;
            tL_messageService.date = message2.date;
            tL_messageService.expire_date = message2.expire_date;
            tL_messageService.action = message2.action;
            tL_messageService.message = message2.message;
            tL_messageService.media = message2.media;
            tL_messageService.flags = message2.flags;
            tL_messageService.flags2 = message2.flags2;
            tL_messageService.rich_message = message2.rich_message;
            tL_messageService.translatedRichMessage = message2.translatedRichMessage;
            tL_messageService.mentioned = message2.mentioned;
            tL_messageService.media_unread = message2.media_unread;
            tL_messageService.out = message2.out;
            tL_messageService.unread = message2.unread;
            tL_messageService.entities = message2.entities;
            tL_messageService.via_bot_name = message2.via_bot_name;
            tL_messageService.reply_markup = message2.reply_markup;
            tL_messageService.views = message2.views;
            tL_messageService.forwards = message2.forwards;
            tL_messageService.replies = message2.replies;
            tL_messageService.edit_date = message2.edit_date;
            tL_messageService.silent = message2.silent;
            tL_messageService.post = message2.post;
            tL_messageService.from_scheduled = message2.from_scheduled;
            tL_messageService.legacy = message2.legacy;
            tL_messageService.edit_hide = message2.edit_hide;
            tL_messageService.pinned = message2.pinned;
            tL_messageService.fwd_from = message2.fwd_from;
            tL_messageService.via_bot_id = message2.via_bot_id;
            tL_messageService.reply_to = message2.reply_to;
            tL_messageService.post_author = message2.post_author;
            tL_messageService.grouped_id = message2.grouped_id;
            tL_messageService.reactions = message2.reactions;
            tL_messageService.restriction_reason = message2.restriction_reason;
            tL_messageService.ttl_period = message2.ttl_period;
            tL_messageService.noforwards = message2.noforwards;
            tL_messageService.invert_media = message2.invert_media;
            tL_messageService.send_state = message2.send_state;
            tL_messageService.fwd_msg_id = message2.fwd_msg_id;
            tL_messageService.attachPath = message2.attachPath;
            tL_messageService.params = message2.params;
            tL_messageService.random_id = message2.random_id;
            tL_messageService.local_id = message2.local_id;
            tL_messageService.dialog_id = message2.dialog_id;
            tL_messageService.ttl = message2.ttl;
            tL_messageService.destroyTime = message2.destroyTime;
            tL_messageService.destroyTimeMillis = message2.destroyTimeMillis;
            tL_messageService.layer = message2.layer;
            tL_messageService.seq_in = message2.seq_in;
            tL_messageService.seq_out = message2.seq_out;
            tL_messageService.with_my_score = message2.with_my_score;
            tL_messageService.replyMessage = message2.replyMessage;
            tL_messageService.reqId = message2.reqId;
            tL_messageService.realId = message2.realId;
            tL_messageService.stickerVerified = message2.stickerVerified;
            tL_messageService.isThreadMessage = message2.isThreadMessage;
            tL_messageService.voiceTranscription = message2.voiceTranscription;
            tL_messageService.voiceTranscriptionOpen = message2.voiceTranscriptionOpen;
            tL_messageService.voiceTranscriptionRated = message2.voiceTranscriptionRated;
            tL_messageService.voiceTranscriptionFinal = message2.voiceTranscriptionFinal;
            tL_messageService.voiceTranscriptionForce = message2.voiceTranscriptionForce;
            tL_messageService.voiceTranscriptionId = message2.voiceTranscriptionId;
            tL_messageService.premiumEffectWasPlayed = message2.premiumEffectWasPlayed;
            tL_messageService.originalLanguage = message2.originalLanguage;
            tL_messageService.translatedToLanguage = message2.translatedToLanguage;
            tL_messageService.translatedText = message2.translatedText;
            tL_messageService.replyStory = message2.replyStory;
            message = tL_messageService;
            C = vqb.C(hh7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = hh7Var.K1;
            hh7 hh7Var22 = new hh7(i32, message, hh7Var.C, wp7.w1(i32).d, wp7.w1(hh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            hh7Var22.Z5();
            this.x0.add(hh7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            ch7 ch7Var = new ch7();
            this.y0 = ch7Var;
            ch7Var.d.addAll(this.x0);
            ch7Var.a = ((hh7) this.x0.get(0)).g1();
            ch7Var.a();
        }
        kg7 kg7Var = new kg7(kc8Var, context);
        this.v0 = kg7Var;
        addView(kg7Var, hyg.c(-1.0f, -1));
        lg7 lg7Var = new lg7(kc8Var, context, this.I0);
        this.w0 = lg7Var;
        lg7Var.setAdapter(new ng7(kc8Var, context, po0Var, e30Var, z));
        og7 og7Var = new og7(kc8Var, b);
        og7Var.O = new rt0(kc8Var, (byte) 9);
        lg7Var.setLayoutManager(og7Var);
        lg7Var.i(new qm3((byte) 7));
        kg7Var.addView(lg7Var, hyg.c(-1.0f, -1));
        if (e30Var != null && e30Var.g) {
            dq3 dq3Var = new dq3(kc8Var, (byte) 28);
            i35 i35Var2 = new i35((Object) kc8Var, (byte) 18);
            e30Var.b = dq3Var;
            e30Var.c = i35Var2;
            TextureView textureView = (TextureView) e30Var.a;
            if (textureView != null) {
                dq3Var.a(textureView);
            }
            if (e30Var.d && (i35Var = (i35) e30Var.c) != null) {
                i35Var.a(Integer.valueOf(e30Var.e), Integer.valueOf(e30Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public vf2 getCell() {
        lg7 lg7Var = this.w0;
        if (lg7Var == null) {
            return null;
        }
        for (int i = 0; i < lg7Var.getChildCount(); i++) {
            if (lg7Var.getChildAt(i) instanceof vf2) {
                return (vf2) lg7Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // cb4
    public final bb4 a() {
        return new qg7(this, getContext());
    }

    @Override // cb4
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // cb4
    public nm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new nm9();
        }
        float scaleX = viewGroup.getScaleX();
        return new nm9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - an.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - an.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + an.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + an.M(71.0f));
    }

    @Override // cb4
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (((hh7) r0.get(0)).U == wd2.b) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        kg7 kg7Var = this.v0;
        kg7Var.measure(i, i2);
        setMeasuredDimension(kg7Var.getMeasuredWidth(), kg7Var.getMeasuredHeight());
        k();
        if (this.F0) {
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - an.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - an.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * an.M(19.0f);
            }
            setPosition(position);
            this.F0 = false;
        }
    }

    public final float r(RectF rectF) {
        jdb jdbVar;
        float y;
        float f;
        float f2;
        float f3;
        float f4 = 2.1474836E9f;
        float f5 = -2.1474836E9f;
        int i = 0;
        float f6 = 2.1474836E9f;
        float f7 = -2.1474836E9f;
        while (true) {
            lg7 lg7Var = this.w0;
            if (i >= lg7Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return an.M(pwa.U0);
            }
            View childAt = lg7Var.getChildAt(i);
            boolean z = childAt instanceof vf2;
            kg7 kg7Var = this.v0;
            if (z) {
                vf2 vf2Var = (vf2) childAt;
                if (vf2Var.getMessageObject() == null || !vf2Var.getMessageObject().s4() || vf2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + kg7Var.getX() + vf2Var.getBackgroundDrawableLeft() + an.M(1.0f);
                    if (this.y0 == null) {
                        x += an.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + kg7Var.getX()) + vf2Var.getBackgroundDrawableRight()) - an.M(1.66f);
                    float M = an.M(2.0f) + childAt.getY() + kg7Var.getY() + vf2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + kg7Var.getY()) + vf2Var.getBackgroundDrawableBottom()) - an.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = vf2Var.getX() + kg7Var.getX() + vf2Var.getPhotoImage().O0;
                    f2 = vf2Var.getPhotoImage().v() + vf2Var.getX() + kg7Var.getX();
                    f3 = vf2Var.getY() + kg7Var.getY() + vf2Var.getPhotoImage().P0;
                    y = vf2Var.getPhotoImage().w() + vf2Var.getY() + kg7Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof yn1) {
                yn1 yn1Var = (yn1) childAt;
                if (yn1Var instanceof fj2) {
                    fj2 fj2Var = (fj2) yn1Var;
                    if (fj2Var.B0 != null && (jdbVar = fj2Var.H0) != null && jdbVar.Q != null) {
                        float x3 = yn1Var.getX() + kg7Var.getX() + yn1Var.getBoundsLeft();
                        float x4 = yn1Var.getX() + kg7Var.getX() + yn1Var.getBoundsRight();
                        float y2 = yn1Var.getY() + kg7Var.getY();
                        float y3 = yn1Var.getY() + kg7Var.getY() + yn1Var.getMeasuredHeight();
                        f4 = Math.min(Math.min(f4, x3), x4);
                        f7 = Math.max(Math.max(f7, x3), x4);
                        f6 = Math.min(Math.min(f6, y2), y3);
                        f5 = Math.max(Math.max(f5, y2), y3);
                    }
                }
            }
            i++;
        }
    }

    public final void s() {
        lg7 lg7Var = this.w0;
        lg7Var.invalidate();
        for (int i = 0; i < lg7Var.getChildCount(); i++) {
            lg7Var.getChildAt(i).invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[LOOP:1: B:36:0x00a4->B:38:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setupTheme(vqb vqbVar) {
        SparseIntArray T0;
        int[] iArr;
        int i;
        dqd i2;
        if (vqbVar == null) {
            this.H0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        eqd eqdVar = fqd.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = vqbVar.y0;
            this.G0 = z;
            eqd Q0 = !z ? fqd.Q0(str2) : fqd.Q0(str);
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? fqd.T0(null, str3, strArr) : fqd.T0(new File(Q0.b), null, strArr);
            this.H0.clear();
            iArr = fqd.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.H0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.H0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.H0);
            }
            s();
        }
        str = string;
        boolean z2 = vqbVar.y0;
        this.G0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        this.H0.clear();
        iArr = fqd.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
