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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ah7 extends hb4 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final yg7 I0;
    public qg7 J0;
    public qg7 K0;
    public qg7 L0;
    public qg7 M0;
    public qg7 N0;
    public qg7 O0;
    public qg7 P0;
    public qg7 Q0;
    public final tg7 v0;
    public final ug7 w0;
    public final ArrayList x0;
    public final lh7 y0;
    public boolean z0;

    public ah7(Context context, PointF pointF, ArrayList arrayList, so0 so0Var, boolean z, g30 g30Var) {
        super(context, pointF);
        m35 m35Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = d7c.I.o();
        this.H0 = new SparseIntArray();
        pc8 pc8Var = (pc8) this;
        this.I0 = new yg7(pc8Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            qh7 qh7Var = (qh7) arrayList.get(i);
            TLRPC.Message message2 = qh7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = crb.C(qh7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = qh7Var.K1;
                qh7 qh7Var2 = new qh7(i3, message, qh7Var.C, cq7.w1(i3).d, cq7.w1(qh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                qh7Var2.Z5();
                this.x0.add(qh7Var2);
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
            C = crb.C(qh7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = qh7Var.K1;
            qh7 qh7Var22 = new qh7(i32, message, qh7Var.C, cq7.w1(i32).d, cq7.w1(qh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            qh7Var22.Z5();
            this.x0.add(qh7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            lh7 lh7Var = new lh7();
            this.y0 = lh7Var;
            lh7Var.d.addAll(this.x0);
            lh7Var.a = ((qh7) this.x0.get(0)).g1();
            lh7Var.a();
        }
        tg7 tg7Var = new tg7(pc8Var, context);
        this.v0 = tg7Var;
        addView(tg7Var, eff.c(-1.0f, -1));
        ug7 ug7Var = new ug7(pc8Var, context, this.I0);
        this.w0 = ug7Var;
        ug7Var.setAdapter(new wg7(pc8Var, context, so0Var, g30Var, z));
        xg7 xg7Var = new xg7(pc8Var, b);
        xg7Var.O = new vt0(pc8Var, (byte) 9);
        ug7Var.setLayoutManager(xg7Var);
        ug7Var.i(new wm3((byte) 7));
        tg7Var.addView(ug7Var, eff.c(-1.0f, -1));
        if (g30Var != null && g30Var.g) {
            jq3 jq3Var = new jq3(pc8Var, (byte) 28);
            m35 m35Var2 = new m35((Object) pc8Var, (byte) 18);
            g30Var.b = jq3Var;
            g30Var.c = m35Var2;
            TextureView textureView = (TextureView) g30Var.a;
            if (textureView != null) {
                jq3Var.a(textureView);
            }
            if (g30Var.d && (m35Var = (m35) g30Var.c) != null) {
                m35Var.a(Integer.valueOf(g30Var.e), Integer.valueOf(g30Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public dg2 getCell() {
        ug7 ug7Var = this.w0;
        if (ug7Var == null) {
            return null;
        }
        for (int i = 0; i < ug7Var.getChildCount(); i++) {
            if (ug7Var.getChildAt(i) instanceof dg2) {
                return (dg2) ug7Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // hb4
    public final gb4 a() {
        return new zg7(this, getContext());
    }

    @Override // hb4
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // hb4
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new sm9();
        }
        float scaleX = viewGroup.getScaleX();
        return new sm9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - cn.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - cn.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + cn.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + cn.M(71.0f));
    }

    @Override // hb4
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (((qh7) r0.get(0)).U == ee2.b) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        tg7 tg7Var = this.v0;
        tg7Var.measure(i, i2);
        setMeasuredDimension(tg7Var.getMeasuredWidth(), tg7Var.getMeasuredHeight());
        k();
        if (this.F0) {
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - cn.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - cn.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * cn.M(19.0f);
            }
            setPosition(position);
            this.F0 = false;
        }
    }

    public final float r(RectF rectF) {
        pdb pdbVar;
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
            ug7 ug7Var = this.w0;
            if (i >= ug7Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return cn.M(xwa.U0);
            }
            View childAt = ug7Var.getChildAt(i);
            boolean z = childAt instanceof dg2;
            tg7 tg7Var = this.v0;
            if (z) {
                dg2 dg2Var = (dg2) childAt;
                if (dg2Var.getMessageObject() == null || !dg2Var.getMessageObject().s4() || dg2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + tg7Var.getX() + dg2Var.getBackgroundDrawableLeft() + cn.M(1.0f);
                    if (this.y0 == null) {
                        x += cn.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + tg7Var.getX()) + dg2Var.getBackgroundDrawableRight()) - cn.M(1.66f);
                    float M = cn.M(2.0f) + childAt.getY() + tg7Var.getY() + dg2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + tg7Var.getY()) + dg2Var.getBackgroundDrawableBottom()) - cn.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = dg2Var.getX() + tg7Var.getX() + dg2Var.getPhotoImage().O0;
                    f2 = dg2Var.getPhotoImage().v() + dg2Var.getX() + tg7Var.getX();
                    f3 = dg2Var.getY() + tg7Var.getY() + dg2Var.getPhotoImage().P0;
                    y = dg2Var.getPhotoImage().w() + dg2Var.getY() + tg7Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof do1) {
                do1 do1Var = (do1) childAt;
                if (do1Var instanceof nj2) {
                    nj2 nj2Var = (nj2) do1Var;
                    if (nj2Var.B0 != null && (pdbVar = nj2Var.H0) != null && pdbVar.Q != null) {
                        float x3 = do1Var.getX() + tg7Var.getX() + do1Var.getBoundsLeft();
                        float x4 = do1Var.getX() + tg7Var.getX() + do1Var.getBoundsRight();
                        float y2 = do1Var.getY() + tg7Var.getY();
                        float y3 = do1Var.getY() + tg7Var.getY() + do1Var.getMeasuredHeight();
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
        ug7 ug7Var = this.w0;
        ug7Var.invalidate();
        for (int i = 0; i < ug7Var.getChildCount(); i++) {
            ug7Var.getChildAt(i).invalidate();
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
    public void setupTheme(crb crbVar) {
        SparseIntArray T0;
        int[] iArr;
        int i;
        b7c i2;
        if (crbVar == null) {
            this.H0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        c7c c7cVar = d7c.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = crbVar.y0;
            this.G0 = z;
            c7c Q0 = !z ? d7c.Q0(str2) : d7c.Q0(str);
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? d7c.T0(null, str3, strArr) : d7c.T0(new File(Q0.b), null, strArr);
            this.H0.clear();
            iArr = d7c.Zl;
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
        boolean z2 = crbVar.y0;
        this.G0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        this.H0.clear();
        iArr = d7c.Zl;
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
