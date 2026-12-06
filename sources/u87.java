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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class u87 extends n64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final s87 F0;
    public j87 G0;
    public j87 H0;
    public j87 I0;
    public j87 J0;
    public j87 K0;
    public j87 L0;
    public j87 M0;
    public j87 N0;
    public final m87 s0;
    public final n87 t0;
    public final ArrayList u0;
    public final f97 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public u87(Context context, PointF pointF, ArrayList arrayList, wm0 wm0Var, boolean z, r10 r10Var) {
        super(context, pointF);
        ox4 ox4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = svb.I.o();
        this.E0 = new SparseIntArray();
        h38 h38Var = (h38) this;
        this.F0 = new s87(h38Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            k97 k97Var = (k97) arrayList.get(i);
            TLRPC.Message message2 = k97Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = ufb.C(k97Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = k97Var.K1;
                k97 k97Var2 = new k97(i3, message, k97Var.C, qh7.s1(i3).d, qh7.s1(k97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                k97Var2.M5();
                this.u0.add(k97Var2);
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
            C = ufb.C(k97Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = k97Var.K1;
            k97 k97Var22 = new k97(i32, message, k97Var.C, qh7.s1(i32).d, qh7.s1(k97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            k97Var22.M5();
            this.u0.add(k97Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            f97 f97Var = new f97();
            this.v0 = f97Var;
            f97Var.d.addAll(this.u0);
            f97Var.a = ((k97) this.u0.get(0)).d1();
            f97Var.a();
        }
        m87 m87Var = new m87(h38Var, context);
        this.s0 = m87Var;
        addView(m87Var, n0f.c(-1.0f, -1));
        n87 n87Var = new n87(h38Var, context, this.F0);
        this.t0 = n87Var;
        n87Var.setAdapter(new q87(h38Var, context, wm0Var, r10Var, z));
        r87 r87Var = new r87(h38Var, b);
        byte b2 = 8;
        r87Var.O = new gs1(h38Var, b2);
        n87Var.setLayoutManager(r87Var);
        n87Var.i(new hs1(b2));
        m87Var.addView(n87Var, n0f.c(-1.0f, -1));
        if (r10Var != null && r10Var.g) {
            cm3 cm3Var = new cm3(h38Var, (byte) 26);
            ox4 ox4Var2 = new ox4((Object) h38Var, (byte) 18);
            r10Var.b = cm3Var;
            r10Var.c = ox4Var2;
            TextureView textureView = (TextureView) r10Var.a;
            if (textureView != null) {
                cm3Var.a(textureView);
            }
            if (r10Var.d && (ox4Var = (ox4) r10Var.c) != null) {
                ox4Var.a(Integer.valueOf(r10Var.e), Integer.valueOf(r10Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public qd2 getCell() {
        n87 n87Var = this.t0;
        if (n87Var == null) {
            return null;
        }
        for (int i = 0; i < n87Var.getChildCount(); i++) {
            if (n87Var.getChildAt(i) instanceof qd2) {
                return (qd2) n87Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // n64
    public final m64 a() {
        return new t87(this, getContext());
    }

    @Override // n64
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // n64
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new zc9();
        }
        float scaleX = viewGroup.getScaleX();
        return new zc9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - ul.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - ul.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + ul.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + ul.M(71.0f));
    }

    @Override // n64
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (((k97) r0.get(0)).U == 1) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        m87 m87Var = this.s0;
        m87Var.measure(i, i2);
        setMeasuredDimension(m87Var.getMeasuredWidth(), m87Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - ul.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - ul.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * ul.M(19.0f);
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
            n87 n87Var = this.t0;
            if (i >= n87Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return ul.M(fma.T0);
            }
            View childAt = n87Var.getChildAt(i);
            boolean z = childAt instanceof qd2;
            m87 m87Var = this.s0;
            if (z) {
                qd2 qd2Var = (qd2) childAt;
                if (qd2Var.getMessageObject() == null || !qd2Var.getMessageObject().h4() || qd2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + m87Var.getX() + qd2Var.getBackgroundDrawableLeft() + ul.M(1.0f);
                    if (this.v0 == null) {
                        x += ul.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + m87Var.getX()) + qd2Var.getBackgroundDrawableRight()) - ul.M(1.66f);
                    float M = ul.M(2.0f) + childAt.getY() + m87Var.getY() + qd2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + m87Var.getY()) + qd2Var.getBackgroundDrawableBottom()) - ul.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = qd2Var.getX() + m87Var.getX() + qd2Var.getPhotoImage().L0;
                    f2 = qd2Var.getPhotoImage().w() + qd2Var.getX() + m87Var.getX();
                    f3 = qd2Var.getY() + m87Var.getY() + qd2Var.getPhotoImage().M0;
                    y = qd2Var.getPhotoImage().x() + qd2Var.getY() + m87Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                if (km1Var.T()) {
                    float x3 = km1Var.getX() + m87Var.getX() + km1Var.getBoundsLeft();
                    float x4 = km1Var.getX() + m87Var.getX() + km1Var.getBoundsRight();
                    float y2 = km1Var.getY() + m87Var.getY();
                    float y3 = km1Var.getY() + m87Var.getY() + km1Var.getMeasuredHeight();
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
        n87 n87Var = this.t0;
        n87Var.invalidate();
        for (int i = 0; i < n87Var.getChildCount(); i++) {
            n87Var.getChildAt(i).invalidate();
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
    public void setupTheme(ufb ufbVar) {
        SparseIntArray S0;
        int[] iArr;
        int i;
        qvb i2;
        if (ufbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (svb.P0(string) == null || svb.P0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (svb.P0(string2) == null || !svb.P0(string2).o()) {
            string2 = "Dark Blue";
        }
        rvb rvbVar = svb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (rvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = ufbVar.y0;
            this.D0 = z;
            rvb P0 = !z ? svb.P0(str2) : svb.P0(str);
            String[] strArr = new String[1];
            String str3 = P0.d;
            S0 = str3 == null ? svb.S0(null, str3, strArr) : svb.S0(new File(P0.b), null, strArr);
            this.E0.clear();
            iArr = svb.fm;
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
        boolean z2 = ufbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = P0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = svb.fm;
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
