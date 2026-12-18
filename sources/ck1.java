// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ck1 extends e implements r18 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public TLRPC.WallPaper I;
    public TLRPC.WallPaper J;
    public TLRPC.WallPaper K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public bi9 O;
    public t7 P;
    public bn9 Q;
    public pj1 R;
    public FrameLayout S;
    public f71 T;
    public lj1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public boolean e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public e p0;
    public mj1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public f6c u0;
    public final SparseIntArray v0;
    public long w;
    public final sf7 w0;
    public long x;
    public final sf7 x0;
    public TLRPC.EmojiStatus y;
    public final sf7 y0;
    public final sf7 z0;

    public ck1(long j) {
        super(null);
        boolean o = j6c.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(j6c.u0(j6c.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        ep7.s1(this.currentAccount).G0().a(j, new x0(this, M0, (byte) 15));
        this.resourceProvider = new bk1(this);
        this.w0 = new sf7(0, false, false, this.resourceProvider);
        this.x0 = new sf7(0, false, true, this.resourceProvider);
        this.y0 = new sf7(0, true, false, this.resourceProvider);
        this.z0 = new sf7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof qj1) {
            ((qj1) view).updateColors();
            return;
        }
        if (view instanceof b3c) {
            ((b3c) view).updateColors();
        } else if (view instanceof tj1) {
            ((tj1) view).updateColors();
        } else if (view instanceof ak1) {
            ((ak1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(j6c.u8) : -1);
        this.actionBar.J((!this.d || this.s == -1) ? getThemedColor(j6c.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(j6c.m8));
        }
        bn9 bn9Var = this.Q;
        if (bn9Var != null && this.d) {
            bn9Var.setBackgroundColor(getThemedColor(j6c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(j6c.U6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.T.U) {
            return;
        }
        int i3 = this.b;
        int h1 = h1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < h1) {
            this.T.setLoading(true);
            getMessagesController().G0().b(j2, this.c, new gj1(this, b4));
            return;
        }
        int[] iArr = {0};
        final hw0 hw0Var = new hw0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
        if (M0 == null) {
            pj4.d("channel is null in ChannelColorAcitivity");
            xv2.v(null, 2131743401, d51.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLRPC.TL_channels_updateColor tL_channels_updateColor = new TLRPC.TL_channels_updateColor();
                    tL_channels_updateColor.channel = getMessagesController().h1(j3);
                    tL_channels_updateColor.for_profile = z;
                    peerColor = M0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        M0.profile_color = peerColor;
                        M0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tL_channels_updateColor.flags |= 4;
                        tL_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tL_channels_updateColor.flags |= 1;
                        tL_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tL_channels_updateColor, new RequestDelegate(this) { // from class: ej1
                        public final /* synthetic */ ck1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            hw0 hw0Var2 = hw0Var;
                            ck1 ck1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!ki2.t(this.I, this.J)) {
                    TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
                    tL_messages_setChatWallPaper.peer = getMessagesController().j1(j2);
                    TLRPC.WallPaper wallPaper = this.J;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(ki2.h(wallPaper));
                        int i4 = tL_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.J;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.J;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.J.id;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tL_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tL_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = ki2.h(this.J);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ej1
                        public final /* synthetic */ ck1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            hw0 hw0Var2 = hw0Var;
                            ck1 ck1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull N0 = getMessagesController().N0(j3);
                    ki2.e(this.currentAccount).p(j2, this.J);
                    if (N0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.J;
                        int i5 = N0.flags2;
                        if (wallPaper4 == null) {
                            N0.flags2 = i5 & (-129);
                            N0.wallpaper = null;
                        } else {
                            N0.flags2 = i5 | 128;
                            N0.wallpaper = wallPaper4;
                        }
                        getMessagesController().c4(N0);
                        v18 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(v18.V, N0, 0, bool, bool);
                    }
                }
                if (gl3.a(this.y, this.H)) {
                    TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus = new TLRPC.TL_channels_updateEmojiStatus();
                    tL_channels_updateEmojiStatus.channel = getMessagesController().h1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tL_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tL_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        M0.emoji_status = this.H;
                        M0.flags |= 512;
                    } else {
                        tL_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        M0.emoji_status = emojiStatus;
                        M0.flags |= 512;
                    }
                    getMessagesController().y5(j2, this.H);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ej1
                        public final /* synthetic */ ck1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            hw0 hw0Var2 = hw0Var;
                            ck1 ck1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        ck1Var.getClass();
                                    }
                                    hw0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.T.setLoading(r13);
                    return;
                }
                getMessagesController().b4(M0, r13);
                v18 notificationCenter2 = getNotificationCenter();
                int i6 = ep7.z5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor2 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor2.channel = getMessagesController().h1(j3);
        tL_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = M0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            M0.color = peerColor2;
            M0.flags2 |= 128;
        }
        int i7 = tL_channels_updateColor2.flags;
        b2 = b;
        tL_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tL_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tL_channels_updateColor2.flags = i7 | 5;
            tL_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tL_channels_updateColor2, new RequestDelegate(this) { // from class: ej1
            public final /* synthetic */ ck1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                hw0 hw0Var2 = hw0Var;
                ck1 ck1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor3 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor3.channel = getMessagesController().h1(j3);
        tL_channels_updateColor3.for_profile = z;
        peerColor = M0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j = this.x;
        if (j == 0) {
        }
        iArr[b3] = iArr[b3] + 1;
        final byte b52 = b2;
        getConnectionsManager().sendRequest(tL_channels_updateColor3, new RequestDelegate(this) { // from class: ej1
            public final /* synthetic */ ck1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                hw0 hw0Var2 = hw0Var;
                ck1 ck1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            ck1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            ck1Var.getClass();
                        }
                        hw0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!ki2.t(this.I, this.J)) {
        }
        if (gl3.a(this.y, this.H)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void J0() {
        bn9 bn9Var = new bn9(getParentActivity(), this.resourceProvider);
        this.Q = bn9Var;
        bn9Var.setSections(false);
    }

    public final View K0(int i) {
        for (int i2 = 0; i2 < this.Q.getChildCount(); i2++) {
            View childAt = this.Q.getChildAt(i2);
            this.Q.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int L0() {
        return getMessagesController().q4.q2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752378;
    }

    public int R0() {
        return getMessagesController().q4.h2.f();
    }

    public int S0() {
        return 2131752379;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().q4.g2.f();
    }

    public int W0() {
        return 2131752284;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752222;
    }

    public int a1() {
        return getMessagesController().q4.p2.f();
    }

    public int b1() {
        return 2131752223;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gl3.a(this.y, this.H) && ki2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        ep7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = dg2.F(M0);
            this.f = F;
            this.e = F;
            long G = dg2.G(M0);
            this.n = G;
            this.h = G;
            int I = dg2.I(M0);
            this.s = I;
            this.r = I;
            long J = dg2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = ki2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(on6.M0(2131752395, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(on6.M0(2131752395, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        bi9 bi9Var = new bi9(R.raw.sun_outline, cm.M(28.0f), cm.M(28.0f), true, null);
        this.O = bi9Var;
        bi9Var.h = true;
        if (this.N) {
            bi9Var.I(35);
            this.O.L(36);
        } else {
            bi9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = j6c.u0(j6c.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        z2b z2bVar2 = this.simpleActionBar;
        if (z2bVar2 != null) {
            f3b C = z2bVar2.C();
            bi9 bi9Var2 = this.O;
            C.getClass();
            c = C.b(1, 0, null, bi9Var2, cm.M(48.0f), null);
        } else {
            c = this.actionBar.w().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(j6c.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        bn9 bn9Var = this.Q;
        pj1 pj1Var = new pj1(this);
        this.R = pj1Var;
        bn9Var.setAdapter(pj1Var);
        new tg5(3);
        this.Q.setLayoutManager(new ug6());
        frameLayout.addView(this.Q, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        byte b = 5;
        this.Q.setOnItemClickListener(new k0(this, N0, b));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.Q.setItemAnimator(pg3Var);
        f71 f71Var = new f71(this.resourceProvider, context, true);
        f71Var.setRoundRadius(24);
        this.T = f71Var;
        f71Var.i(on6.M0(2131754203, null), false, true);
        this.T.setOnClickListener(new o91(this, (byte) 8));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            m7c.h(j6c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, zdf.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, zdf.e(-1, 68, 80));
        setBulletinDelegate(new iz(this, b));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    @Override // r18
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.s3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == v18.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().G0().a(j, new gj1(this, b));
        } else if (i == v18.A1 && j == ((Long) objArr[0]).longValue()) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var == null || aw5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof qj1)) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.H = null;
                }
                q1();
                m1(true);
                r1();
                o1(true);
                return;
            }
            if (i == this.b0) {
                Activity parentActivity = getParentActivity();
                f6c f6cVar = this.resourceProvider;
                gj1 gj1Var = new gj1(this, b);
                ha5 ha5Var = new ha5(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = yh2.e2;
                d42 d42Var = new d42(parentActivity, this, false, false, false, f6cVar);
                d42Var.Y0(on6.M0(2131752098, null));
                d42Var.g3 = new ph2(d42Var, tL_premium_boostsStatus, f6cVar, ha5Var, this.a, gj1Var, this);
                d42Var.X0(1, false);
                d42Var.u0();
                d42Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                d42Var.show();
                return;
            }
            return;
        }
        int i3 = this.n0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                ro5 ro5Var = new ro5(-j2);
                ro5Var.q0(chatFull);
                presentFragment(ro5Var);
                return;
            }
            return;
        }
        if (i == this.Y) {
            f = this.n;
        } else if (i == this.g0) {
            f = this.x;
        } else {
            if (i != this.j0) {
                j = 0;
                if (i != this.l0) {
                    int T0 = T0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < T0) {
                        i1(29);
                        return;
                    }
                    ro5 ro5Var2 = new ro5(-j2, 0);
                    ro5Var2.q0(chatFull);
                    presentFragment(ro5Var2);
                    return;
                }
                qj1 qj1Var = (qj1) view;
                boolean z = i == this.j0;
                fj1 fj1Var = new fj1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? j6c.u0(j6c.p6, this.resourceProvider) : qj1Var.f;
                if (this.U == null) {
                    pm pmVar = qj1Var.c;
                    zha[] zhaVarArr = new zha[1];
                    boolean z2 = ((float) (qj1Var.getHeight() + qj1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = cm.M(330.0f);
                    Point point = cm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(cm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = pmVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof rm) {
                            ((rm) drawable).n(pmVar);
                        }
                        drawableArr[1] = null;
                    }
                    pmVar.f();
                    qj1Var.f();
                    Rect rect = cm.Q;
                    rect.set(pmVar.getBounds());
                    int M2 = z2 ? (cm.M(12.0f) + (-rect.centerY())) - min : (-(qj1Var.getHeight() - rect.centerY())) - cm.M(16.0f);
                    kj1 kj1Var = new kj1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, fj1Var, zhaVarArr);
                    kj1Var.k1 = true;
                    kj1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    kj1Var.setSaveState(3);
                    kj1Var.x(pmVar, qj1Var);
                    lj1 lj1Var = new lj1(this, kj1Var);
                    this.U = lj1Var;
                    zhaVarArr[0] = lj1Var;
                    lj1Var.showAsDropDown(qj1Var, 0, M2, 53);
                    zhaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : gl3.f(emojiStatus);
        }
        j = f;
        if (i != this.l0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(cj1 cj1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            vo7 vo7Var = getMessagesController().K3;
            uo7 d = vo7Var == null ? null : vo7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                if (this.r != this.s) {
                    vo7 vo7Var2 = getMessagesController().L3;
                    uo7 d2 = vo7Var2 != null ? vo7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().q4.f2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 25;
                        if (!gl3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!ki2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(ki2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        jj1 jj1Var = new jj1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        jj1Var.m1(cj1Var);
                        jj1Var.l1(this.c, true);
                        long j = this.a;
                        jj1Var.n1(j);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                        if (M0 != null) {
                            jj1Var.K2 = new m21(this, M0, b);
                        }
                        showDialog(jj1Var);
                        this.T.setLoading(false);
                        return;
                    }
                }
                i2 = 20;
                int i32 = i;
                if (this.h != this.n) {
                    i2 = 27;
                }
                if (this.w != this.x) {
                    i2 = 28;
                }
                byte b2 = 25;
                if (!gl3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!ki2.t(this.I, this.J)) {
                }
                int i42 = i2;
                if (getParentActivity() == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        i = 0;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        byte b22 = 25;
        if (!gl3.a(this.y, this.H)) {
        }
        if (!ki2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        f6c f6cVar = this.resourceProvider;
        if (f6cVar instanceof bk1) {
            ck1 ck1Var = ((bk1) f6cVar).a;
            ck1Var.N = !ck1Var.N;
            ck1Var.s1();
            ck1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        j6c.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            vo7 vo7Var = getMessagesController().K3;
            uo7 d = vo7Var == null ? null : vo7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().q4.f2.f());
        }
        if (this.r != this.s) {
            vo7 vo7Var2 = getMessagesController().L3;
            uo7 d2 = vo7Var2 != null ? vo7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!gl3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !ki2.t(this.I, this.J) ? Math.max(i, a1()) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c1() || this.b < h1();
    }

    public final void j1(boolean z, boolean z2) {
        if (this.t0 != z) {
            this.t0 = z;
            if (z2) {
                bi9 bi9Var = this.O;
                bi9Var.L(z ? bi9Var.e[0] : 0);
                bi9 bi9Var2 = this.O;
                if (bi9Var2 != null) {
                    bi9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.O.e[0] - 1 : 0;
            this.O.J(i, false, true);
            this.O.L(i);
            t7 t7Var = this.P;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = on6.M0(2131752394, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752393, null);
        alertDialog$Builder.g(on6.M0(2131751328, null), new wd(this) { // from class: ij1
            public final /* synthetic */ ck1 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i) {
                byte b2 = b;
                ck1 ck1Var = this.b;
                switch (b2) {
                    case 0:
                        ck1Var.finishFragment();
                        break;
                    default:
                        ck1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(on6.M0(2131754201, null), new wd(this) { // from class: ij1
            public final /* synthetic */ ck1 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i) {
                byte b22 = b2;
                ck1 ck1Var = this.b;
                switch (b22) {
                    case 0:
                        ck1Var.finishFragment();
                        break;
                    default:
                        ck1Var.I0();
                        break;
                }
            }
        });
        showDialog(eeVar);
        m7c.X((TextView) eeVar.d(-2), j6c.k7, getResourceProvider());
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            pj1 pj1Var = this.R;
            if (pj1Var != null) {
                pj1Var.f();
            }
            m1(true);
        }
    }

    public void m1(boolean z) {
        if (this.T == null || this.c == null) {
            return;
        }
        int h1 = h1();
        if (this.b >= h1) {
            this.T.g(null, z);
            return;
        }
        if (this.M == null) {
            this.M = new SpannableStringBuilder("l");
            mq2 mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
            mq2Var.n = 1;
            this.M.setSpan(mq2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) on6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(j6c.u8) : -1);
            this.actionBar.J((!this.d || this.s == -1) ? getThemedColor(j6c.p8) : -1, false);
            this.actionBar.I(getThemedColor(j6c.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        cm.e0(this.Q, new ao0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(j6c.U6));
        }
        this.T.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < h1() || !c1()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, v18.Y2);
        getNotificationCenter().b(this, v18.s3);
        getNotificationCenter().b(this, v18.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.Y2);
        getNotificationCenter().n(this, v18.s3);
        getNotificationCenter().n(this, v18.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = cm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        zh0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), cm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        u16 u16Var = this.mSystemInsets;
        onInsets(u16Var.a, u16Var.b, u16Var.c, u16Var.d);
    }

    public final void p1(boolean z) {
        ug7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof k9c) {
            k9c k9cVar = (k9c) K0;
            bf2[] cells = k9cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                bf2 bf2Var = cells[i];
                if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = f29.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            k9cVar.setOverrideBackground(e);
        }
        if (K02 instanceof mj8) {
            ((mj8) K02).a(this.f, z);
        } else if (K02 instanceof tj1) {
            ((tj1) K02).a(this.f, z);
        }
        if (K03 instanceof qj1) {
            qj1 qj1Var = (qj1) K03;
            qj1Var.a(this.currentAccount, this.f, true);
            qj1Var.c(this.n, false, z);
        }
        if (K04 instanceof ak1) {
            ak1 ak1Var = (ak1) K04;
            String h = ki2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            ak1Var.a(h, z);
            ak1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof vj1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                vj1 vj1Var = (vj1) K0;
                uj1 uj1Var = vj1Var.b;
                uo7 a = uo7.a(emojiStatus);
                uj1Var.c(a, true);
                vj1Var.a.c(a, true);
                uj1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                vj1 vj1Var2 = (vj1) K0;
                uj1 uj1Var2 = vj1Var2.b;
                int i = this.s;
                uj1Var2.b(i, true);
                vj1Var2.a.b(vj1Var2.h.currentAccount, i, true);
                uj1Var2.d(this.x, false, true);
            }
            vj1 vj1Var3 = (vj1) K0;
            uj1 uj1Var3 = vj1Var3.b;
            uj1Var3.e(gl3.f(this.H), false, true);
            uj1Var3.a(this.f);
            vj1Var3.updateColors();
        }
        if (K02 instanceof mj8) {
            ((mj8) K02).a(this.s, true);
        } else if (K02 instanceof tj1) {
            ((tj1) K02).a(this.f, true);
        }
        if (K03 instanceof qj1) {
            qj1 qj1Var = (qj1) K03;
            qj1Var.a(this.currentAccount, this.s, false);
            qj1Var.c(this.x, false, true);
        }
        if (K04 instanceof qj1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((qj1) K04).b(uo7.a(emojiStatus2));
            } else {
                ((qj1) K04).a(this.currentAccount, this.s, false);
            }
            ((qj1) K04).c(gl3.f(this.H), gl3.A(this.H), true);
        }
        boolean z = K05 instanceof qj1;
        long j = this.a;
        if (z) {
            qj1 qj1Var2 = (qj1) K05;
            qj1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 == null || (stickerSet2 = N0.emojiset) == null) {
                qj1Var2.c(0L, false, false);
            } else {
                qj1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof qj1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 == null || (stickerSet = N02.stickerset) == null) {
                ((qj1) K06).c(0L, false, false);
            } else {
                ((qj1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        pj1 pj1Var;
        pj1 pj1Var2;
        this.W = 0;
        this.X = true;
        this.Y = 2;
        this.Z = 3;
        this.a0 = 4;
        this.b0 = 5;
        this.c0 = 6;
        this.d0 = 7;
        this.f0 = 8;
        this.V = 10;
        this.g0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (pj1Var = this.R) != null) {
                pj1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (pj1Var2 = this.R) != null) {
                pj1Var2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.j0 = i2 + 1;
        this.V = i2 + 3;
        this.k0 = i2 + 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[LOOP:1: B:32:0x009a->B:34:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        SparseIntArray R0;
        int[] iArr;
        int i;
        h6c i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (j6c.O0(string) == null || j6c.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        i6c i6cVar = j6c.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            i6c O0 = !this.N ? j6c.O0(str2) : j6c.O0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? j6c.R0(null, str3, strArr) : j6c.R0(new File(O0.b), null, strArr);
            iArr = j6c.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.v0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < R0.size(); i++) {
                this.v0.put(R0.keyAt(i), R0.valueAt(i));
            }
            i2 = O0.i(false);
            if (i2 != null) {
                i2.d(R0, this.v0);
            }
            this.C0.setColor(j6c.u0(j6c.X6, this.resourceProvider));
            this.L = f29.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof k9c) {
                return;
            }
            ((k9c) K0).setOverrideBackground(this.L);
            return;
        }
        str = string;
        if (!this.N) {
        }
        this.v0.clear();
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        iArr = j6c.Zl;
        if (iArr != null) {
        }
        while (i < R0.size()) {
        }
        i2 = O0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(j6c.u0(j6c.X6, this.resourceProvider));
        this.L = f29.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof k9c) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(f6c f6cVar) {
        this.u0 = f6cVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
