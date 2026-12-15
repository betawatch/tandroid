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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class ha7 extends e74 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final fa7 F0;
    public w97 G0;
    public w97 H0;
    public w97 I0;
    public w97 J0;
    public w97 K0;
    public w97 L0;
    public w97 M0;
    public w97 N0;
    public final aa7 s0;
    public final ba7 t0;
    public final ArrayList u0;
    public final sa7 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public ha7(Context context, PointF pointF, ArrayList arrayList, cn0 cn0Var, boolean z, v10 v10Var) {
        super(context, pointF);
        ey4 ey4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = vxb.I.o();
        this.E0 = new SparseIntArray();
        f58 f58Var = (f58) this;
        this.F0 = new fa7(f58Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            xa7 xa7Var = (xa7) arrayList.get(i);
            TLRPC.Message message2 = xa7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = whb.C(xa7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = xa7Var.K1;
                xa7 xa7Var2 = new xa7(i3, message, xa7Var.C, ij7.s1(i3).d, ij7.s1(xa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                xa7Var2.P5();
                this.u0.add(xa7Var2);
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
            C = whb.C(xa7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = xa7Var.K1;
            xa7 xa7Var22 = new xa7(i32, message, xa7Var.C, ij7.s1(i32).d, ij7.s1(xa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            xa7Var22.P5();
            this.u0.add(xa7Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            sa7 sa7Var = new sa7();
            this.v0 = sa7Var;
            sa7Var.d.addAll(this.u0);
            sa7Var.a = ((xa7) this.u0.get(0)).d1();
            sa7Var.a();
        }
        aa7 aa7Var = new aa7(f58Var, context);
        this.s0 = aa7Var;
        addView(aa7Var, x2f.c(-1.0f, -1));
        ba7 ba7Var = new ba7(f58Var, context, this.F0);
        this.t0 = ba7Var;
        ba7Var.setAdapter(new da7(f58Var, context, cn0Var, v10Var, z));
        ea7 ea7Var = new ea7(f58Var, b);
        byte b2 = 8;
        ea7Var.O = new is1(f58Var, b2);
        ba7Var.setLayoutManager(ea7Var);
        ba7Var.i(new js1(b2));
        aa7Var.addView(ba7Var, x2f.c(-1.0f, -1));
        if (v10Var != null && v10Var.g) {
            sm3 sm3Var = new sm3(f58Var, (byte) 27);
            ey4 ey4Var2 = new ey4((Object) f58Var, (byte) 18);
            v10Var.b = sm3Var;
            v10Var.c = ey4Var2;
            TextureView textureView = (TextureView) v10Var.a;
            if (textureView != null) {
                sm3Var.a(textureView);
            }
            if (v10Var.d && (ey4Var = (ey4) v10Var.c) != null) {
                ey4Var.a(Integer.valueOf(v10Var.e), Integer.valueOf(v10Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yd2 getCell() {
        ba7 ba7Var = this.t0;
        if (ba7Var == null) {
            return null;
        }
        for (int i = 0; i < ba7Var.getChildCount(); i++) {
            if (ba7Var.getChildAt(i) instanceof yd2) {
                return (yd2) ba7Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // e74
    public final d74 a() {
        return new ga7(this, getContext());
    }

    @Override // e74
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // e74
    public xe9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new xe9();
        }
        float scaleX = viewGroup.getScaleX();
        return new xe9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - bm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - bm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + bm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + bm.M(71.0f));
    }

    @Override // e74
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (((xa7) r0.get(0)).U == bc2.b) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        aa7 aa7Var = this.s0;
        aa7Var.measure(i, i2);
        setMeasuredDimension(aa7Var.getMeasuredWidth(), aa7Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - bm.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - bm.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * bm.M(19.0f);
            }
            setPosition(position);
            this.C0 = false;
        }
    }

    public final float r(RectF rectF) {
        r4b r4bVar;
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
            ba7 ba7Var = this.t0;
            if (i >= ba7Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return bm.M(doa.U0);
            }
            View childAt = ba7Var.getChildAt(i);
            boolean z = childAt instanceof yd2;
            aa7 aa7Var = this.s0;
            if (z) {
                yd2 yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == null || !yd2Var.getMessageObject().i4() || yd2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + aa7Var.getX() + yd2Var.getBackgroundDrawableLeft() + bm.M(1.0f);
                    if (this.v0 == null) {
                        x += bm.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + aa7Var.getX()) + yd2Var.getBackgroundDrawableRight()) - bm.M(1.66f);
                    float M = bm.M(2.0f) + childAt.getY() + aa7Var.getY() + yd2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + aa7Var.getY()) + yd2Var.getBackgroundDrawableBottom()) - bm.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = yd2Var.getX() + aa7Var.getX() + yd2Var.getPhotoImage().L0;
                    f2 = yd2Var.getPhotoImage().w() + yd2Var.getX() + aa7Var.getX();
                    f3 = yd2Var.getY() + aa7Var.getY() + yd2Var.getPhotoImage().M0;
                    y = yd2Var.getPhotoImage().x() + yd2Var.getY() + aa7Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                if (lm1Var instanceof ih2) {
                    ih2 ih2Var = (ih2) lm1Var;
                    if (ih2Var.y0 != null && (r4bVar = ih2Var.E0) != null && r4bVar.Q != null) {
                        float x3 = lm1Var.getX() + aa7Var.getX() + lm1Var.getBoundsLeft();
                        float x4 = lm1Var.getX() + aa7Var.getX() + lm1Var.getBoundsRight();
                        float y2 = lm1Var.getY() + aa7Var.getY();
                        float y3 = lm1Var.getY() + aa7Var.getY() + lm1Var.getMeasuredHeight();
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
        ba7 ba7Var = this.t0;
        ba7Var.invalidate();
        for (int i = 0; i < ba7Var.getChildCount(); i++) {
            ba7Var.getChildAt(i).invalidate();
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
    public void setupTheme(whb whbVar) {
        SparseIntArray R0;
        int[] iArr;
        int i;
        txb i2;
        if (whbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (vxb.O0(string) == null || vxb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (vxb.O0(string2) == null || !vxb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        uxb uxbVar = vxb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (uxbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = whbVar.y0;
            this.D0 = z;
            uxb O0 = !z ? vxb.O0(str2) : vxb.O0(str);
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? vxb.R0(null, str3, strArr) : vxb.R0(new File(O0.b), null, strArr);
            this.E0.clear();
            iArr = vxb.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.E0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < R0.size(); i++) {
                this.E0.put(R0.keyAt(i), R0.valueAt(i));
            }
            i2 = O0.i(false);
            if (i2 != null) {
                i2.d(R0, this.E0);
            }
            s();
        }
        str = string;
        boolean z2 = whbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = vxb.Zl;
        if (iArr != null) {
        }
        while (i < R0.size()) {
        }
        i2 = O0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
