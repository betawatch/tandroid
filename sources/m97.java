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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class m97 extends p64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final k97 F0;
    public b97 G0;
    public b97 H0;
    public b97 I0;
    public b97 J0;
    public b97 K0;
    public b97 L0;
    public b97 M0;
    public b97 N0;
    public final e97 s0;
    public final f97 t0;
    public final ArrayList u0;
    public final x97 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public m97(Context context, PointF pointF, ArrayList arrayList, cn0 cn0Var, boolean z, v10 v10Var) {
        super(context, pointF);
        qx4 qx4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = jwb.I.o();
        this.E0 = new SparseIntArray();
        c48 c48Var = (c48) this;
        this.F0 = new k97(c48Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            ca7 ca7Var = (ca7) arrayList.get(i);
            TLRPC.Message message2 = ca7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = kgb.C(ca7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = ca7Var.K1;
                ca7 ca7Var2 = new ca7(i3, message, ca7Var.C, li7.s1(i3).d, li7.s1(ca7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                ca7Var2.N5();
                this.u0.add(ca7Var2);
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
            C = kgb.C(ca7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = ca7Var.K1;
            ca7 ca7Var22 = new ca7(i32, message, ca7Var.C, li7.s1(i32).d, li7.s1(ca7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            ca7Var22.N5();
            this.u0.add(ca7Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            x97 x97Var = new x97();
            this.v0 = x97Var;
            x97Var.d.addAll(this.u0);
            x97Var.a = ((ca7) this.u0.get(0)).d1();
            x97Var.a();
        }
        e97 e97Var = new e97(c48Var, context);
        this.s0 = e97Var;
        addView(e97Var, b1f.c(-1.0f, -1));
        f97 f97Var = new f97(c48Var, context, this.F0);
        this.t0 = f97Var;
        f97Var.setAdapter(new i97(c48Var, context, cn0Var, v10Var, z));
        j97 j97Var = new j97(c48Var, b);
        byte b2 = 8;
        j97Var.O = new js1(c48Var, b2);
        f97Var.setLayoutManager(j97Var);
        f97Var.i(new ks1(b2));
        e97Var.addView(f97Var, b1f.c(-1.0f, -1));
        if (v10Var != null && v10Var.g) {
            fm3 fm3Var = new fm3(c48Var, (byte) 26);
            qx4 qx4Var2 = new qx4((Object) c48Var, (byte) 18);
            v10Var.b = fm3Var;
            v10Var.c = qx4Var2;
            TextureView textureView = (TextureView) v10Var.a;
            if (textureView != null) {
                fm3Var.a(textureView);
            }
            if (v10Var.d && (qx4Var = (qx4) v10Var.c) != null) {
                qx4Var.a(Integer.valueOf(v10Var.e), Integer.valueOf(v10Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public td2 getCell() {
        f97 f97Var = this.t0;
        if (f97Var == null) {
            return null;
        }
        for (int i = 0; i < f97Var.getChildCount(); i++) {
            if (f97Var.getChildAt(i) instanceof td2) {
                return (td2) f97Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // p64
    public final o64 a() {
        return new l97(this, getContext());
    }

    @Override // p64
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // p64
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new vd9();
        }
        float scaleX = viewGroup.getScaleX();
        return new vd9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - am.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - am.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + am.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + am.M(71.0f));
    }

    @Override // p64
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (((ca7) r0.get(0)).U == 1) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        e97 e97Var = this.s0;
        e97Var.measure(i, i2);
        setMeasuredDimension(e97Var.getMeasuredWidth(), e97Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - am.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - am.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * am.M(19.0f);
            }
            setPosition(position);
            this.C0 = false;
        }
    }

    public final float r(RectF rectF) {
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
            f97 f97Var = this.t0;
            if (i >= f97Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return am.M(uma.T0);
            }
            View childAt = f97Var.getChildAt(i);
            boolean z = childAt instanceof td2;
            e97 e97Var = this.s0;
            if (z) {
                td2 td2Var = (td2) childAt;
                if (td2Var.getMessageObject() == null || !td2Var.getMessageObject().h4() || td2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + e97Var.getX() + td2Var.getBackgroundDrawableLeft() + am.M(1.0f);
                    if (this.v0 == null) {
                        x += am.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + e97Var.getX()) + td2Var.getBackgroundDrawableRight()) - am.M(1.66f);
                    float M = am.M(2.0f) + childAt.getY() + e97Var.getY() + td2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + e97Var.getY()) + td2Var.getBackgroundDrawableBottom()) - am.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = td2Var.getX() + e97Var.getX() + td2Var.getPhotoImage().L0;
                    f2 = td2Var.getPhotoImage().w() + td2Var.getX() + e97Var.getX();
                    f3 = td2Var.getY() + e97Var.getY() + td2Var.getPhotoImage().M0;
                    y = td2Var.getPhotoImage().x() + td2Var.getY() + e97Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof mm1) {
                mm1 mm1Var = (mm1) childAt;
                if (mm1Var.R()) {
                    float x3 = mm1Var.getX() + e97Var.getX() + mm1Var.getBoundsLeft();
                    float x4 = mm1Var.getX() + e97Var.getX() + mm1Var.getBoundsRight();
                    float y2 = mm1Var.getY() + e97Var.getY();
                    float y3 = mm1Var.getY() + e97Var.getY() + mm1Var.getMeasuredHeight();
                    f4 = Math.min(Math.min(f4, x3), x4);
                    f7 = Math.max(Math.max(f7, x3), x4);
                    f6 = Math.min(Math.min(f6, y2), y3);
                    f5 = Math.max(Math.max(f5, y2), y3);
                }
            }
            i++;
        }
    }

    public final void s() {
        f97 f97Var = this.t0;
        f97Var.invalidate();
        for (int i = 0; i < f97Var.getChildCount(); i++) {
            f97Var.getChildAt(i).invalidate();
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
    public void setupTheme(kgb kgbVar) {
        SparseIntArray S0;
        int[] iArr;
        int i;
        hwb i2;
        if (kgbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (jwb.P0(string) == null || jwb.P0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
            string2 = "Dark Blue";
        }
        iwb iwbVar = jwb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = kgbVar.y0;
            this.D0 = z;
            iwb P0 = !z ? jwb.P0(str2) : jwb.P0(str);
            String[] strArr = new String[1];
            String str3 = P0.d;
            S0 = str3 == null ? jwb.S0(null, str3, strArr) : jwb.S0(new File(P0.b), null, strArr);
            this.E0.clear();
            iArr = jwb.fm;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.E0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < S0.size(); i++) {
                this.E0.put(S0.keyAt(i), S0.valueAt(i));
            }
            i2 = P0.i(false);
            if (i2 != null) {
                i2.d(S0, this.E0);
            }
            s();
        }
        str = string;
        boolean z2 = kgbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = P0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = jwb.fm;
        if (iArr != null) {
        }
        while (i < S0.size()) {
        }
        i2 = P0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
