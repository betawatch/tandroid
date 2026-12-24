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
import org.telegram.tlgen.TLMethod_channels_updateColor;
import org.telegram.tlgen.TLMethod_channels_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_messages_setChatWallPaper;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class fj1 extends e implements tw7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public cd9 L;
    public t7 M;
    public bi9 N;
    public si1 O;
    public FrameLayout P;
    public l61 Q;
    public oi1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public pi1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public k0c r0;
    public int s;
    public final SparseIntArray s0;
    public final eb7 t0;
    public final eb7 u0;
    public final eb7 v0;
    public long w;
    public final eb7 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public fj1(long j) {
        super(null);
        boolean o = p0c.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(p0c.u0(p0c.X6, this.resourceProvider));
        this.x0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.y0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        pk7.u1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new ej1(this);
        this.t0 = new eb7(0, false, false, this.resourceProvider);
        this.u0 = new eb7(0, false, true, this.resourceProvider);
        this.v0 = new eb7(0, true, false, this.resourceProvider);
        this.w0 = new eb7(0, true, true, this.resourceProvider);
    }

    public static void g1(View view) {
        if (view instanceof ti1) {
            ((ti1) view).updateColors();
            return;
        }
        if (view instanceof gxb) {
            ((gxb) view).updateColors();
        } else if (view instanceof wi1) {
            ((wi1) view).updateColors();
        } else if (view instanceof dj1) {
            ((dj1) view).updateColors();
        }
    }

    public void A0() {
        z0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(p0c.m8));
        }
        bi9 bi9Var = this.N;
        if (bi9Var != null && this.d) {
            bi9Var.setBackgroundColor(getThemedColor(p0c.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(p0c.U6));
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
    public final void B0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.Q.R) {
            return;
        }
        int i3 = this.b;
        int a1 = a1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < a1) {
            this.Q.setLoading(true);
            getMessagesController().G0().b(j2, this.c, new ji1(this, b4));
            return;
        }
        int[] iArr = {0};
        final pv0 pv0Var = new pv0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
        if (M0 == null) {
            zf4.d("channel is null in ChannelColorAcitivity");
            xu2.u(null, 2131743356, j41.b0(this), R.raw.error, 36);
            return;
        }
        this.Q.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLMethod_channels_updateColor tLMethod_channels_updateColor = new TLMethod_channels_updateColor();
                    tLMethod_channels_updateColor.channel = getMessagesController().h1(j3);
                    tLMethod_channels_updateColor.for_profile = z;
                    peerColor = M0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        M0.profile_color = peerColor;
                        M0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tLMethod_channels_updateColor.flags |= 4;
                        tLMethod_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tLMethod_channels_updateColor.flags |= 1;
                        tLMethod_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateColor, new RequestDelegate(this) { // from class: hi1
                        public final /* synthetic */ fj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            pv0 pv0Var2 = pv0Var;
                            fj1 fj1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!hh2.t(this.F, this.G)) {
                    TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
                    tLMethod_messages_setChatWallPaper.peer = getMessagesController().l1(j2);
                    TLRPC.WallPaper wallPaper = this.G;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(hh2.h(wallPaper));
                        int i4 = tLMethod_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.G;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.G;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.G.id;
                                tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tLMethod_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tLMethod_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tLMethod_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tLMethod_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = hh2.h(this.G);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new RequestDelegate(this) { // from class: hi1
                        public final /* synthetic */ fj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            pv0 pv0Var2 = pv0Var;
                            fj1 fj1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull N0 = getMessagesController().N0(j3);
                    hh2.e(this.currentAccount).p(j2, this.G);
                    if (N0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.G;
                        int i5 = N0.flags2;
                        if (wallPaper4 == null) {
                            N0.flags2 = i5 & (-129);
                            N0.wallpaper = null;
                        } else {
                            N0.flags2 = i5 | 128;
                            N0.wallpaper = wallPaper4;
                        }
                        getMessagesController().e4(N0);
                        xw7 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(xw7.V, N0, 0, bool, bool);
                    }
                }
                if (qi3.a(this.y, this.E)) {
                    TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus = new TLMethod_channels_updateEmojiStatus();
                    tLMethod_channels_updateEmojiStatus.channel = getMessagesController().h1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.E;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tLMethod_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tLMethod_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        M0.emoji_status = this.E;
                        M0.flags |= 512;
                    } else {
                        tLMethod_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        M0.emoji_status = emojiStatus;
                        M0.flags |= 512;
                    }
                    getMessagesController().A5(j2, this.E);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: hi1
                        public final /* synthetic */ fj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            pv0 pv0Var2 = pv0Var;
                            fj1 fj1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        fj1Var.getClass();
                                    }
                                    pv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.Q.setLoading(r13);
                    return;
                }
                getMessagesController().d4(M0, r13);
                xw7 notificationCenter2 = getNotificationCenter();
                int i6 = pk7.w5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor2 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor2.channel = getMessagesController().h1(j3);
        tLMethod_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = M0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            M0.color = peerColor2;
            M0.flags2 |= 128;
        }
        int i7 = tLMethod_channels_updateColor2.flags;
        b2 = b;
        tLMethod_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tLMethod_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tLMethod_channels_updateColor2.flags = i7 | 5;
            tLMethod_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor2, new RequestDelegate(this) { // from class: hi1
            public final /* synthetic */ fj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                pv0 pv0Var2 = pv0Var;
                fj1 fj1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLMethod_channels_updateColor tLMethod_channels_updateColor3 = new TLMethod_channels_updateColor();
        tLMethod_channels_updateColor3.channel = getMessagesController().h1(j3);
        tLMethod_channels_updateColor3.for_profile = z;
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
        getConnectionsManager().sendRequest(tLMethod_channels_updateColor3, new RequestDelegate(this) { // from class: hi1
            public final /* synthetic */ fj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                pv0 pv0Var2 = pv0Var;
                fj1 fj1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            fj1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                        } else {
                            fj1Var.getClass();
                        }
                        pv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!hh2.t(this.F, this.G)) {
        }
        if (qi3.a(this.y, this.E)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void C0() {
        bi9 bi9Var = new bi9(getParentActivity(), this.resourceProvider);
        this.N = bi9Var;
        bi9Var.setSections(false);
    }

    public final View D0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int E0() {
        return getMessagesController().n4.v2.f();
    }

    public int F0() {
        return 0;
    }

    public int G0() {
        return 0;
    }

    public final TLRPC.Document H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long I0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int J0() {
        return 2131752375;
    }

    public int K0() {
        return getMessagesController().n4.m2.f();
    }

    public int L0() {
        return 2131752376;
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 3;
    }

    public int O0() {
        return getMessagesController().n4.l2.f();
    }

    public int P0() {
        return 2131752281;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 0;
    }

    public int S0() {
        return 2131752219;
    }

    public int T0() {
        return getMessagesController().n4.u2.f();
    }

    public int U0() {
        return 2131752220;
    }

    public final boolean V0() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && qi3.a(this.y, this.E) && hh2.t(this.F, this.G)) ? false : true;
    }

    public boolean W0() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof ti1)) {
            if (i == this.f0) {
                this.s = -1;
                this.x = 0L;
                if (this.E instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.E = null;
                }
                j1();
                f1(true);
                k1();
                h1(true);
                return;
            }
            if (i == this.Y) {
                Activity parentActivity = getParentActivity();
                k0c k0cVar = this.resourceProvider;
                ji1 ji1Var = new ji1(this, b);
                d65 d65Var = new d65(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = vg2.b2;
                u22 u22Var = new u22(parentActivity, this, false, false, false, k0cVar);
                u22Var.Y0(wi6.M0(2131752095, null));
                u22Var.d3 = new mg2(u22Var, tL_premium_boostsStatus, k0cVar, d65Var, this.a, ji1Var, this);
                u22Var.X0(1, false);
                u22Var.v0();
                u22Var.p1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                u22Var.show();
                return;
            }
            return;
        }
        int i3 = this.k0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                kk5 kk5Var = new kk5(-j2);
                kk5Var.j0(chatFull);
                presentFragment(kk5Var);
                return;
            }
            return;
        }
        if (i == this.V) {
            f = this.n;
        } else if (i == this.d0) {
            f = this.x;
        } else {
            if (i != this.g0) {
                j = 0;
                if (i != this.i0) {
                    int M0 = M0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < M0) {
                        b1(29);
                        return;
                    }
                    kk5 kk5Var2 = new kk5(-j2, 0);
                    kk5Var2.j0(chatFull);
                    presentFragment(kk5Var2);
                    return;
                }
                ti1 ti1Var = (ti1) view;
                boolean z = i == this.g0;
                ii1 ii1Var = new ii1(this, i, view);
                int u0 = this.E instanceof TLRPC.TL_emojiStatusCollectible ? p0c.u0(p0c.p6, this.resourceProvider) : ti1Var.f;
                if (this.R == null) {
                    om omVar = ti1Var.c;
                    zba[] zbaVarArr = new zba[1];
                    boolean z2 = ((float) (ti1Var.getHeight() + ti1Var.getTop())) > ((float) this.N.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = omVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof qm) {
                            ((qm) drawable).n(omVar);
                        }
                        drawableArr[1] = null;
                    }
                    omVar.f();
                    ti1Var.f();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(ti1Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    ni1 ni1Var = new ni1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, ii1Var, zbaVarArr);
                    ni1Var.h1 = true;
                    ni1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    ni1Var.setSaveState(3);
                    ni1Var.x(omVar, ti1Var);
                    oi1 oi1Var = new oi1(this, ni1Var);
                    this.R = oi1Var;
                    zbaVarArr[0] = oi1Var;
                    oi1Var.showAsDropDown(ti1Var, 0, M2, 53);
                    zbaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.E;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : qi3.f(emojiStatus);
        }
        j = f;
        if (i != this.i0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(fi1 fi1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            gk7 gk7Var = getMessagesController().H3;
            fk7 d = gk7Var == null ? null : gk7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                byte b = 24;
                if (this.r != this.s) {
                    gk7 gk7Var2 = getMessagesController().I3;
                    fk7 d2 = gk7Var2 != null ? gk7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().n4.k2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && O0() > this.b) {
                            i2 = 28;
                        }
                        if (!qi3.a(this.y, this.E) && K0() > this.b) {
                            i2 = !(this.E instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!hh2.t(this.F, this.G)) {
                            i2 = !TextUtils.isEmpty(hh2.h(this.G)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        mi1 mi1Var = new mi1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        mi1Var.n1(fi1Var);
                        mi1Var.m1(this.c, true);
                        long j = this.a;
                        mi1Var.o1(j);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                        if (M0 != null) {
                            mi1Var.H2 = new f41(this, M0, b);
                        }
                        showDialog(mi1Var);
                        this.Q.setLoading(false);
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
                if (!qi3.a(this.y, this.E)) {
                    if (!(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!hh2.t(this.F, this.G)) {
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
        byte b2 = 24;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        if (!qi3.a(this.y, this.E)) {
        }
        if (!hh2.t(this.F, this.G)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void Z0() {
        k0c k0cVar = this.resourceProvider;
        if (k0cVar instanceof ej1) {
            fj1 fj1Var = ((ej1) k0cVar).a;
            fj1Var.K = !fj1Var.K;
            fj1Var.l1();
            fj1Var.h1(false);
        } else {
            this.K = !this.K;
            l1();
        }
        c1(this.K, true);
        h1(false);
        p0c.wm++;
    }

    public final int a1() {
        int i = 0;
        if (this.e != this.f) {
            gk7 gk7Var = getMessagesController().H3;
            fk7 d = gk7Var == null ? null : gk7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.k2.f());
        }
        if (this.r != this.s) {
            gk7 gk7Var2 = getMessagesController().I3;
            fk7 d2 = gk7Var2 != null ? gk7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, O0());
        }
        if (!qi3.a(this.y, this.E)) {
            i = Math.max(i, K0());
        }
        return !hh2.t(this.F, this.G) ? Math.max(i, T0()) : i;
    }

    public final void c1(boolean z, boolean z2) {
        if (this.q0 != z) {
            this.q0 = z;
            if (z2) {
                cd9 cd9Var = this.L;
                cd9Var.L(z ? cd9Var.e[0] : 0);
                cd9 cd9Var2 = this.L;
                if (cd9Var2 != null) {
                    cd9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.L.e[0] - 1 : 0;
            this.L.J(i, false, true);
            this.L.L(i);
            t7 t7Var = this.M;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        pk7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = bf2.F(M0);
            this.f = F;
            this.e = F;
            long G = bf2.G(M0);
            this.n = G;
            this.h = G;
            int I = bf2.I(M0);
            this.s = I;
            this.r = I;
            long J = bf2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = hh2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(wi6.M0(2131752392, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(wi6.M0(2131752392, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        cd9 cd9Var = new cd9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = cd9Var;
        cd9Var.h = true;
        if (this.K) {
            cd9Var.I(35);
            this.L.L(36);
        } else {
            cd9Var.L(0);
            this.L.I(0);
        }
        this.L.a0 = true;
        int u0 = p0c.u0(p0c.D9, this.resourceProvider);
        this.L.M(u0, "Sunny");
        this.L.M(u0, "Path 6");
        this.L.M(u0, "Path");
        this.L.M(u0, "Path 5");
        dxa dxaVar2 = this.simpleActionBar;
        if (dxaVar2 != null) {
            jxa D = dxaVar2.D();
            cd9 cd9Var2 = this.L;
            D.getClass();
            c = D.b(1, 0, null, cd9Var2, bm.M(48.0f), null);
        } else {
            c = this.actionBar.w().c(1, this.L);
        }
        this.M = c;
        FrameLayout frameLayout = new FrameLayout(context);
        k1();
        C0();
        if (this.d) {
            this.N.setBackgroundColor(getThemedColor(p0c.U6));
        } else {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        }
        bi9 bi9Var = this.N;
        si1 si1Var = new si1(this);
        this.O = si1Var;
        bi9Var.setAdapter(si1Var);
        new jc5(3);
        this.N.setLayoutManager(new cc6());
        frameLayout.addView(this.N, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.N.setItemAnimator(qe3Var);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.Q = l61Var;
        l61Var.i(wi6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new u81(this, (byte) 8));
        f1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            r1c.h(p0c.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, n6f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, n6f.e(-1, 68, 80));
        setBulletinDelegate(new dz(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131752391, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752390, null);
        alertDialog$Builder.g(wi6.M0(2131751325, null), new vd(this) { // from class: li1
            public final /* synthetic */ fj1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void u(de deVar2, int i) {
                byte b2 = b;
                fj1 fj1Var = this.b;
                switch (b2) {
                    case 0:
                        fj1Var.finishFragment();
                        break;
                    default:
                        fj1Var.B0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(wi6.M0(2131754201, null), new vd(this) { // from class: li1
            public final /* synthetic */ fj1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void u(de deVar2, int i) {
                byte b22 = b2;
                fj1 fj1Var = this.b;
                switch (b22) {
                    case 0:
                        fj1Var.finishFragment();
                        break;
                    default:
                        fj1Var.B0();
                        break;
                }
            }
        });
        showDialog(deVar);
        r1c.X((TextView) deVar.d(-2), p0c.k7, getResourceProvider());
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.v3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                e1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == xw7.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().G0().a(j, new ji1(this, b));
        } else if (i == xw7.A1 && j == ((Long) objArr[0]).longValue()) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var == null || tr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            si1 si1Var = this.O;
            if (si1Var != null) {
                si1Var.f();
            }
            f1(true);
        }
    }

    public void f1(boolean z) {
        if (this.Q == null || this.c == null) {
            return;
        }
        int a1 = a1();
        if (this.b >= a1) {
            this.Q.g(null, z);
            return;
        }
        if (this.J == null) {
            this.J = new SpannableStringBuilder("l");
            gp2 gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
            gp2Var.n = 1;
            this.J.setSpan(gp2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) wi6.G(a1, "BoostLevelRequired", new Object[0]));
        this.Q.g(spannableStringBuilder, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.N;
    }

    public void h1(boolean z) {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(p0c.u8) : -1);
            this.actionBar.K((!this.d || this.s == -1) ? getThemedColor(p0c.p8) : -1, false);
            this.actionBar.J(getThemedColor(p0c.n8), false);
        }
        if (z) {
            return;
        }
        this.O.f();
        bm.e0(this.N, new hn0(this));
        if (this.d) {
            this.P.setBackgroundColor(getThemedColor(p0c.U6));
        }
        this.Q.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void i1(boolean z) {
        fc7 messageObject;
        View D0 = D0(this.T);
        View D02 = D0(this.U ? 1 : 0);
        View D03 = D0(this.V);
        View D04 = D0(this.X);
        if (D0 instanceof p3c) {
            p3c p3cVar = (p3c) D0;
            yd2[] cells = p3cVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                yd2 yd2Var = cells[i];
                if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = cx8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            p3cVar.setOverrideBackground(e);
        }
        if (D02 instanceof ke8) {
            ((ke8) D02).a(this.f, z);
        } else if (D02 instanceof wi1) {
            ((wi1) D02).a(this.f, z);
        }
        if (D03 instanceof ti1) {
            ti1 ti1Var = (ti1) D03;
            ti1Var.a(this.currentAccount, this.f, true);
            ti1Var.c(this.n, false, z);
        }
        if (D04 instanceof dj1) {
            dj1 dj1Var = (dj1) D04;
            String h = hh2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            dj1Var.a(h, z);
            dj1Var.setGalleryWallpaper(this.H);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !V0() || this.b < a1();
    }

    public final void j1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View D0 = D0(this.a0);
        View D02 = D0(this.c0);
        View D03 = D0(this.d0);
        View D04 = D0(this.g0);
        View D05 = D0(this.i0);
        View D06 = D0(this.k0);
        if (D0 instanceof yi1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                yi1 yi1Var = (yi1) D0;
                xi1 xi1Var = yi1Var.b;
                fk7 a = fk7.a(emojiStatus);
                xi1Var.c(a, true);
                yi1Var.a.c(a, true);
                xi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                yi1 yi1Var2 = (yi1) D0;
                xi1 xi1Var2 = yi1Var2.b;
                int i = this.s;
                xi1Var2.b(i, true);
                yi1Var2.a.b(yi1Var2.h.currentAccount, i, true);
                xi1Var2.d(this.x, false, true);
            }
            yi1 yi1Var3 = (yi1) D0;
            xi1 xi1Var3 = yi1Var3.b;
            xi1Var3.e(qi3.f(this.E), false, true);
            xi1Var3.a(this.f);
            yi1Var3.updateColors();
        }
        if (D02 instanceof ke8) {
            ((ke8) D02).a(this.s, true);
        } else if (D02 instanceof wi1) {
            ((wi1) D02).a(this.f, true);
        }
        if (D03 instanceof ti1) {
            ti1 ti1Var = (ti1) D03;
            ti1Var.a(this.currentAccount, this.s, false);
            ti1Var.c(this.x, false, true);
        }
        if (D04 instanceof ti1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ti1) D04).b(fk7.a(emojiStatus2));
            } else {
                ((ti1) D04).a(this.currentAccount, this.s, false);
            }
            ((ti1) D04).c(qi3.f(this.E), qi3.A(this.E), true);
        }
        boolean z = D05 instanceof ti1;
        long j = this.a;
        if (z) {
            ti1 ti1Var2 = (ti1) D05;
            ti1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 == null || (stickerSet2 = N0.emojiset) == null) {
                ti1Var2.c(0L, false, false);
            } else {
                ti1Var2.c(I0(stickerSet2), false, false);
            }
        }
        if (D06 instanceof ti1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 == null || (stickerSet = N02.stickerset) == null) {
                ((ti1) D06).c(0L, false, false);
            } else {
                ((ti1) D06).d(H0(stickerSet));
            }
        }
        k1();
    }

    public void k1() {
        si1 si1Var;
        si1 si1Var2;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.f0 >= 0;
            this.S = 11;
            this.f0 = 10;
            if (!z && (si1Var = this.O) != null) {
                si1Var.i(10);
                this.O.g(this.d0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (si1Var2 = this.O) != null) {
                si1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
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
    public final void l1() {
        SparseIntArray S0;
        int[] iArr;
        int i;
        n0c i2;
        View D0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (p0c.P0(string) == null || p0c.P0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
            string2 = "Dark Blue";
        }
        o0c o0cVar = p0c.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            o0c P0 = !this.K ? p0c.P0(str2) : p0c.P0(str);
            this.s0.clear();
            String[] strArr = new String[1];
            String str3 = P0.d;
            S0 = str3 == null ? p0c.S0(null, str3, strArr) : p0c.S0(new File(P0.b), null, strArr);
            iArr = p0c.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.s0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < S0.size(); i++) {
                this.s0.put(S0.keyAt(i), S0.valueAt(i));
            }
            i2 = P0.i(false);
            if (i2 != null) {
                i2.d(S0, this.s0);
            }
            this.z0.setColor(p0c.u0(p0c.X6, this.resourceProvider));
            this.I = cx8.e(this.I, this.currentAccount, this.G, this.K);
            D0 = D0(this.T);
            if (D0 instanceof p3c) {
                return;
            }
            ((p3c) D0).setOverrideBackground(this.I);
            return;
        }
        str = string;
        if (!this.K) {
        }
        this.s0.clear();
        String[] strArr2 = new String[1];
        String str32 = P0.d;
        if (str32 == null) {
        }
        iArr = p0c.Zl;
        if (iArr != null) {
        }
        while (i < S0.size()) {
        }
        i2 = P0.i(false);
        if (i2 != null) {
        }
        this.z0.setColor(p0c.u0(p0c.X6, this.resourceProvider));
        this.I = cx8.e(this.I, this.currentAccount, this.G, this.K);
        D0 = D0(this.T);
        if (D0 instanceof p3c) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < a1() || !V0()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().b1();
        getNotificationCenter().b(this, xw7.Y2);
        getNotificationCenter().b(this, xw7.v3);
        getNotificationCenter().b(this, xw7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.Y2);
        getNotificationCenter().n(this, xw7.v3);
        getNotificationCenter().n(this, xw7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.P == null) {
            return;
        }
        int M = bm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.P.setLayoutParams(layoutParams);
        }
        if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
            this.P.setPadding(i, 0, i3, i4);
        }
        oh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), bm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            A0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hx5 hx5Var = this.mSystemInsets;
        onInsets(hx5Var.a, hx5Var.b, hx5Var.c, hx5Var.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(k0c k0cVar) {
        this.r0 = k0cVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void z0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(p0c.u8) : -1);
        this.actionBar.K((!this.d || this.s == -1) ? getThemedColor(p0c.p8) : -1, false);
    }

    public void b1(int i) {
    }
}
