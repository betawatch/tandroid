// default package

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getChannelDefaultEmojiStatuses;
import org.telegram.tlgen.TLMethod_account_getChannelRestrictedStatusEmojis;
import org.telegram.tlgen.TLMethod_account_getDefaultEmojiStatuses;
import org.telegram.tlgen.TLMethod_account_getDefaultProfilePhotoEmojis;
import org.telegram.tlgen.TLMethod_account_getRecentEmojiStatuses;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_contacts_getTopPeers;
import org.telegram.tlgen.TLMethod_contacts_resetTopPeerRating;
import org.telegram.tlgen.TLMethod_help_getPremiumPromo;
import org.telegram.tlgen.TLMethod_messages_faveSticker;
import org.telegram.tlgen.TLMethod_messages_getAllDrafts;
import org.telegram.tlgen.TLMethod_messages_getAllStickers;
import org.telegram.tlgen.TLMethod_messages_getArchivedStickers;
import org.telegram.tlgen.TLMethod_messages_getAttachMenuBots;
import org.telegram.tlgen.TLMethod_messages_getAvailableReactions;
import org.telegram.tlgen.TLMethod_messages_getDefaultTagReactions;
import org.telegram.tlgen.TLMethod_messages_getEmojiStickers;
import org.telegram.tlgen.TLMethod_messages_getFavedStickers;
import org.telegram.tlgen.TLMethod_messages_getFeaturedEmojiStickers;
import org.telegram.tlgen.TLMethod_messages_getFeaturedStickers;
import org.telegram.tlgen.TLMethod_messages_getMaskStickers;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_messages_getRecentReactions;
import org.telegram.tlgen.TLMethod_messages_getRecentStickers;
import org.telegram.tlgen.TLMethod_messages_getSavedGifs;
import org.telegram.tlgen.TLMethod_messages_getSearchCounters;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_getTopReactions;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.tlgen.TLMethod_messages_readFeaturedStickers;
import org.telegram.tlgen.TLMethod_messages_saveDraft;
import org.telegram.tlgen.TLMethod_messages_saveRecentSticker;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchEmojiStickerSets;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_messages_uninstallStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i57 extends li0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile i57[] c2 = new i57[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final gm6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final jv6 C1;
    public final i3a D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final jv6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public TLRPC.TL_help_premiumPromo H;
    public final long[] H0;
    public boolean H1;
    public boolean I;
    public final ArrayList[] I0;
    public final ArrayList I1;
    public int J;
    public final Long[] J0;
    public final ArrayList J1;
    public final ArrayList[] K;
    public final boolean[] K0;
    public final ArrayList K1;
    public final jv6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final jv6 M;
    public final HashSet M0;
    public boolean M1;
    public final jv6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public TLRPC.TL_emojiList P1;
    public final jv6 Q;
    public int Q0;
    public TLRPC.TL_emojiList Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public TLRPC.TL_emojiList R1;
    public TLRPC.TL_messages_stickerSet S;
    public long S0;
    public TLRPC.TL_emojiList S1;
    public TLRPC.TL_messages_stickerSet T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public pl9 U0;
    public final jv6 U1;
    public final jv6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final jv6 X;
    public TLRPC.User X0;
    public final Runnable[] Y;
    public TLRPC.Chat Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public TLRPC.TL_attachMenuBots b;
    public final long[] b0;
    public final boolean[] b1;
    public boolean c;
    public final int[] c0;
    public final ArrayList c1;
    public boolean d;
    public final HashMap d0;
    public final ArrayList d1;
    public int e;
    public final HashMap e0;
    public ArrayList e1;
    public int f;
    public final int[] f0;
    public final SparseArray[] f1;
    public jv6 g0;
    public final ArrayList g1;
    public final ArrayList h;
    public HashMap h0;
    public String h1;
    public HashMap i0;
    public int i1;
    public final ArrayList[] j0;
    public boolean j1;
    public final boolean[] k0;
    public boolean k1;
    public final boolean[] l0;
    public boolean l1;
    public ArrayList m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public ArrayList o1;
    public boolean p0;
    public ArrayList p1;
    public boolean q0;
    public boolean q1;
    public final HashMap r;
    public boolean r0;
    public boolean r1;
    public String s;
    public boolean s0;
    public final HashMap s1;
    public final long[] t0;
    public final jv6 t1;
    public final int[] u0;
    public final jv6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final jv6 w1;
    public int x;
    public final jv6[] x0;
    public final jv6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final jv6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new gm6((byte) 10);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public i57(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        this.b = new TLRPC.TL_attachMenuBots();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        boolean z2 = false;
        byte b = 1;
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new jv6[]{new jv6(), new jv6(), new jv6(), new jv6(), new jv6(), new jv6()};
        this.M = new jv6();
        this.N = new jv6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new jv6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new jv6();
        this.W = new HashSet();
        this.X = new jv6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new jv6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        byte b3 = 9;
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new jv6[]{new jv6(), new jv6()};
        this.y0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.z0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.A0 = new boolean[2];
        this.B0 = new boolean[2];
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.H0 = new long[4];
        this.I0 = new ArrayList[4];
        this.J0 = new Long[4];
        this.K0 = new boolean[4];
        this.L0 = new boolean[4];
        this.M0 = new HashSet();
        this.O0 = new HashMap();
        this.a1 = new int[]{0, 0};
        this.b1 = new boolean[]{false, false};
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.g1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = new jv6();
        this.u1 = new jv6();
        this.w1 = new jv6();
        this.x1 = new jv6();
        this.y1 = new jv6();
        this.B1 = new HashMap();
        this.C1 = new jv6();
        this.D1 = new HashMap();
        this.E1 = new jv6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new jv6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = bs1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.A(key).longValue();
                serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (key.startsWith("r_")) {
                z = false;
            } else {
                z = key.startsWith("rt_");
                if (!z) {
                    TLRPC.DraftMessage TLdeserialize = TLRPC.DraftMessage.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        jv6 jv6Var = (jv6) this.x1.f(longValue);
                        if (jv6Var == null) {
                            jv6Var = new jv6();
                            this.x1.k(longValue, jv6Var);
                        }
                        jv6Var.k(key.startsWith("t_") ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                jv6 jv6Var2 = (jv6) this.y1.f(longValue);
                if (jv6Var2 == null) {
                    jv6Var2 = new jv6();
                    this.y1.k(longValue, jv6Var2);
                }
                jv6Var2.k(z ? Utilities.z(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new u37(this, arrayList, b));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = bs1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new zi2(f64.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.v(l2.getString("theme_" + i4, "")));
            try {
                f64 c = f64.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new zi2(c));
                }
                mj2.s.b(new d25(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new i3a(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean B(int i, ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                int i4 = messageEntity.offset;
                if (z) {
                    if (i4 >= i) {
                        continue;
                    }
                    if (i4 + messageEntity.length <= i) {
                        return true;
                    }
                } else {
                    if (i4 > i) {
                        continue;
                    }
                    if (i4 + messageEntity.length <= i) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean B0(TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        if (inputaicomposestyle != null) {
            return inputaicomposestyle.tone == null && TextUtils.isEmpty(inputaicomposestyle.to_lang) && !inputaicomposestyle.emojify;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String m = jz6.m(j, i == 0 ? "sdid_" : "bdid_");
            List l = g2b.l(a.b);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((b2b) l.get(i3)).b.equals(m)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, v5c v5cVar, v5c v5cVar2, boolean z) {
        v5c v5cVar3 = new v5c(v5cVar);
        if (v5cVar2 != null) {
            if (z) {
                v5cVar3.c(v5cVar2);
            } else {
                v5cVar3.a = v5cVar2.a;
                v5cVar3.d = v5cVar2.d;
            }
        }
        if (characterStyle instanceof w5c) {
            return new w5c(v5cVar3, 0);
        }
        if (characterStyle instanceof esc) {
            return new esc(((esc) characterStyle).getURL(), v5cVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
            TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList2.get(i);
            if (messageEntity.getClass() != messageEntity2.getClass() || messageEntity.offset != messageEntity2.offset || messageEntity.length != messageEntity2.length || !TextUtils.equals(messageEntity.url, messageEntity2.url) || !TextUtils.equals(messageEntity.language, messageEntity2.language) || (((messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) && ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_inputMessageEntityMentionName) messageEntity2).user_id) || (((messageEntity instanceof TLRPC.TL_messageEntityMentionName) && ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id != ((TLRPC.TL_messageEntityMentionName) messageEntity2).user_id) || ((messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) && ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id != ((TLRPC.TL_messageEntityCustomEmoji) messageEntity2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList X0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void X1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", arrayList.size());
        edit.putLong("hash", j);
        for (int i = 0; i < arrayList.size(); i++) {
            TLObject tLObject = (TLObject) arrayList.get(i);
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            edit.putString("object_" + i, Utilities.f(serializedData.toByteArray()));
        }
        edit.apply();
    }

    public static void a(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (co coVar : (co[]) spannable.getSpans(0, spannable.length(), co.class)) {
                if (coVar != null) {
                    spannable.removeSpan(coVar);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(tL_messageEntityCustomEmoji.document != null ? new co(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static TLRPC.TL_inputStickerSetID c0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return null;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        return tL_inputStickerSetID;
    }

    public static TLRPC.TL_inputStickerSetItem d0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_inputStickerSetItem.document = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        tL_inputDocument.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
            tL_messageEntitySpoiler.offset = i3;
            tL_messageEntitySpoiler.length = i4 - i3;
            arrayList.add(tL_messageEntitySpoiler);
        }
        if ((i & 1) != 0) {
            TLRPC.TL_messageEntityBold tL_messageEntityBold = new TLRPC.TL_messageEntityBold();
            tL_messageEntityBold.offset = i3;
            tL_messageEntityBold.length = i4 - i3;
            arrayList.add(tL_messageEntityBold);
        }
        if ((i & 2) != 0) {
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            tL_messageEntityItalic.offset = i3;
            tL_messageEntityItalic.length = i4 - i3;
            arrayList.add(tL_messageEntityItalic);
        }
        if ((i & 4) != 0) {
            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode.offset = i3;
            tL_messageEntityCode.length = i4 - i3;
            arrayList.add(tL_messageEntityCode);
        }
        if ((i & 8) != 0) {
            TLRPC.TL_messageEntityStrike tL_messageEntityStrike = new TLRPC.TL_messageEntityStrike();
            tL_messageEntityStrike.offset = i3;
            tL_messageEntityStrike.length = i4 - i3;
            arrayList.add(tL_messageEntityStrike);
        }
        if ((i & 16) != 0) {
            TLRPC.TL_messageEntityUnderline tL_messageEntityUnderline = new TLRPC.TL_messageEntityUnderline();
            tL_messageEntityUnderline.offset = i3;
            tL_messageEntityUnderline.length = i4 - i3;
            arrayList.add(tL_messageEntityUnderline);
        }
    }

    public static i57 e0(int i) {
        i57 i57Var;
        i57 i57Var2 = c2[i];
        if (i57Var2 != null) {
            return i57Var2;
        }
        synchronized (d2) {
            i57Var = c2[i];
            if (i57Var == null) {
                i57[] i57VarArr = c2;
                i57 i57Var3 = new i57(i);
                i57VarArr[i] = i57Var3;
                i57Var = i57Var3;
            }
        }
        return i57Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(w5c w5cVar, int i, int i3, Spannable spannable, boolean z) {
        v5c v5cVar;
        int i4;
        try {
            int i5 = i;
            int i6 = i3;
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(i5, i6, CharacterStyle.class);
            if (characterStyleArr != null && characterStyleArr.length > 0) {
                int i7 = 0;
                int i8 = 0;
                while (i8 < characterStyleArr.length) {
                    CharacterStyle characterStyle = characterStyleArr[i8];
                    v5c v5cVar2 = w5cVar != null ? w5cVar.b : new v5c();
                    if (characterStyle instanceof w5c) {
                        v5cVar = ((w5c) characterStyle).b;
                    } else if (characterStyle instanceof esc) {
                        v5cVar = ((esc) characterStyle).a;
                        if (v5cVar == null) {
                            v5cVar = new v5c();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (v5cVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(M(characterStyle, v5cVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (w5cVar != null) {
                                    spannable.setSpan(M(characterStyle, v5cVar, v5cVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(M(characterStyle, v5cVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (w5cVar != null) {
                                            spannable.setSpan(M(characterStyle, v5cVar, v5cVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(M(characterStyle, v5cVar, v5cVar2, z), spanStart, spanEnd, 33);
                            if (w5cVar != null) {
                                spannable.setSpan(new w5c(new v5c(v5cVar2), i7), spanEnd, i6, 33);
                            }
                            i6 = spanStart;
                        }
                        i4 = i5;
                        if (spanEnd >= i6) {
                        }
                        i5 = i4;
                    }
                    i8++;
                    i7 = 0;
                }
            }
            if (w5cVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(w5cVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public static void g(qh7 qh7Var, Spannable spannable) {
        i(qh7Var.k.entities, qh7Var.v, spannable, -1);
    }

    public static void h(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        i(arrayList, charSequence, spannable, -1);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (w5c w5cVar : (w5c[]) spannable.getSpans(0, spannable.length(), w5c.class)) {
            spannable.removeSpan(w5cVar);
        }
        int i8 = 1;
        int i9 = 100;
        if (arrayList == null || arrayList.size() <= 100) {
            if (arrayList == null || arrayList.isEmpty() || charSequence == null || charSequence.length() == 0 || arrayList.size() > 1000) {
                i3 = 1;
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i10);
                    if (messageEntity != null) {
                        arrayList3.add(messageEntity);
                    }
                }
                Collections.sort(arrayList3, new gm6((byte) 9));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i11);
                        if (messageEntity2.length <= 0 || (i6 = messageEntity2.offset) < 0 || i6 >= charSequence.length() || (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            i3 = i8;
                            i5 = i9;
                        } else {
                            v5c v5cVar = new v5c();
                            int i13 = messageEntity2.offset;
                            v5cVar.b = i13;
                            v5cVar.c = Math.min(messageEntity2.length, charSequence.length() - v5cVar.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                v5cVar.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                v5cVar.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                v5cVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                v5cVar.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                v5cVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 4;
                                v5cVar.a = 4;
                            } else {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    v5cVar.a = 64;
                                    v5cVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    v5cVar.a = 64;
                                    v5cVar.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    v5cVar.a = 128;
                                    v5cVar.d = messageEntity2;
                                }
                                i7 = 64;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                v5cVar.a = i7;
                            }
                            v5cVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (v5cVar.b < v5cVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(v5cVar);
                                        }
                                    } else {
                                        i5 = 100;
                                    }
                                } else {
                                    i12++;
                                    if (i12 > 10000) {
                                        i3 = i8;
                                        break loop3;
                                    }
                                    v5c v5cVar2 = (v5c) arrayList4.get(i14);
                                    int i15 = v5cVar.b;
                                    i3 = i8;
                                    int i16 = v5cVar2.b;
                                    if (i15 > i16) {
                                        int i17 = v5cVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (v5cVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            v5c v5cVar3 = new v5c(v5cVar);
                                            v5cVar3.c(v5cVar2);
                                            v5cVar3.c = v5cVar2.c;
                                            i14++;
                                            arrayList4.add(i14, v5cVar3);
                                            size3++;
                                            int i18 = v5cVar.b;
                                            v5cVar.b = v5cVar2.c;
                                            v5cVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            v5c v5cVar4 = new v5c(v5cVar);
                                            v5cVar4.c(v5cVar2);
                                            arrayList4.add(i14 + 1, v5cVar4);
                                            v5c v5cVar5 = new v5c(v5cVar2);
                                            v5cVar5.b = v5cVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, v5cVar5);
                                            size3 += 2;
                                            int i182 = v5cVar.b;
                                            v5cVar.b = v5cVar2.c;
                                            v5cVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = v5cVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = v5cVar2.c;
                                            if (i19 == i20) {
                                                v5cVar2.c(v5cVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                v5c v5cVar6 = new v5c(v5cVar);
                                                v5cVar6.b = v5cVar2.c;
                                                i14++;
                                                arrayList4.add(i14, v5cVar6);
                                                size3++;
                                                v5cVar2.c(v5cVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                v5c v5cVar7 = new v5c(v5cVar2);
                                                v5cVar7.c(v5cVar);
                                                v5cVar7.c = v5cVar.c;
                                                i14++;
                                                arrayList4.add(i14, v5cVar7);
                                                size3++;
                                                v5cVar2.b = v5cVar.c;
                                            }
                                            v5cVar.c = i16;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    }
                                }
                            }
                        }
                        i11++;
                        i9 = i5;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        int size4 = arrayList4.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            v5c v5cVar8 = (v5c) arrayList4.get(i21);
                            int i22 = v5cVar8.b;
                            if (i22 >= 0 && i22 < (i4 = v5cVar8.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            }
            v0 = arrayList2 != null ? arrayList2 : v0(arrayList, charSequence, i);
        } else {
            v0 = v0(arrayList, charSequence, i);
            i3 = 1;
        }
        for (int i23 = 0; i23 < Math.min(1000, v0.size()); i23++) {
            v5c v5cVar9 = (v5c) v0.get(i23);
            f(new w5c(v5cVar9, 0), v5cVar9.b, v5cVar9.c, spannable, i3);
        }
    }

    public static int i0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia r1 = qh7.r1(message);
        if (r1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (r1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (!(r1 instanceof TLRPC.TL_messageMediaDocument)) {
            if (!message.entities.isEmpty()) {
                for (int i = 0; i < message.entities.size(); i++) {
                    TLRPC.MessageEntity messageEntity = message.entities.get(i);
                    if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail)) {
                        return 3;
                    }
                }
            }
            return -1;
        }
        TLRPC.Document document = r1.document;
        if (document == null) {
            return -1;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i3 = 0; i3 < document.attributes.size(); i3++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                z = documentAttribute.round_message;
                z3 = !z;
                z2 = z;
            } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                z4 = true;
            } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                z = documentAttribute.voice;
                z6 = !z;
            } else if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                z5 = true;
            }
        }
        if (z || z2) {
            return 2;
        }
        if (z3 && !z4 && !z5) {
            return 0;
        }
        if (z5) {
            return -1;
        }
        if (z4) {
            return 5;
        }
        return z6 ? 4 : 1;
    }

    public static void j(TLRPC.DraftMessage draftMessage, SpannableString spannableString) {
        i(draftMessage.entities, draftMessage.message, spannableString, v28.m4);
    }

    public static boolean k(TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        return (B0(inputaicomposestyle) || B0(inputaicomposestyle2)) ? B0(inputaicomposestyle) == B0(inputaicomposestyle2) : inputaicomposestyle.emojify == inputaicomposestyle2.emojify && TextUtils.equals(inputaicomposestyle.to_lang, inputaicomposestyle2.to_lang) && TL_aicompose.InputAiComposeTone.equals(inputaicomposestyle.tone, inputaicomposestyle2.tone);
    }

    public static TLRPC.TL_attachMenuBotIcon m0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList = tL_attachMenuBot.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon = arrayList.get(i);
            i++;
            TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = tL_attachMenuBotIcon;
            if (tL_attachMenuBotIcon2.name.equals("default_static")) {
                return tL_attachMenuBotIcon2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, j45 j45Var) {
        TLRPC.MessageEntity messageEntity;
        URLSpan[] uRLSpanArr;
        CharSequence charSequence2 = charSequence;
        Matcher matcher = pattern.matcher(charSequence2);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            boolean z = !(charSequence2 instanceof Spannable) || (uRLSpanArr = (URLSpan[]) ((Spannable) charSequence2).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) == null || uRLSpanArr.length <= 0;
            if (z) {
                messageEntity = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i4);
                    if ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode)) {
                        int start = matcher.start() - i3;
                        int end = matcher.end() - i3;
                        int i5 = messageEntity2.offset;
                        if (cn.D1(start, end, i5, messageEntity2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i6 = messageEntity2.offset + messageEntity2.length;
                            if (!cn.D1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i6)) {
                                if (!cn.D1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i6)) {
                                    continue;
                                } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) && i6 == matcher.end() - i3 && matcher.end(1) - i3 > messageEntity2.offset) {
                                    messageEntity = messageEntity2;
                                }
                            }
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                messageEntity = null;
            }
            if (z) {
                charSequence2 = ((Object) charSequence2.subSequence(0, matcher.start() - i3)) + group + ((Object) charSequence2.subSequence(matcher.end() - i3, charSequence2.length()));
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) j45Var.l(null);
                messageEntity3.offset = matcher.start() - i3;
                int length = group.length();
                messageEntity3.length = length;
                int i7 = messageEntity3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i9);
                    int i10 = messageEntity4.offset;
                    if (i10 > i8) {
                        messageEntity4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        messageEntity4.offset = i10 - 2;
                    }
                }
                if (messageEntity != null) {
                    messageEntity.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str = messageEntity.url;
                    if (str != null && str.endsWith(substring)) {
                        String str2 = messageEntity.url;
                        messageEntity.url = str2.substring(0, str2.length() - substring.length());
                    }
                }
                arrayList.add(messageEntity3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return charSequence2;
    }

    public static void p1(ImageReceiver imageReceiver, tz5 tz5Var, String str) {
        if (ml6.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.c0(tz5Var, str, null, null, 0, 11);
        }
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = s(j, document.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(TLRPC.Document document) {
        if (document == null) {
            return -1L;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                if (inputStickerSet instanceof TLRPC.TL_inputStickerSetID) {
                    return inputStickerSet.id;
                }
                return -1L;
            }
        }
        return -1L;
    }

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                if (!((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.archived) {
                    j = s(j, r3.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (!z || (!((qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || qh7.X4(message) || qh7.F3(message)) || qh7.r1(message).ttl_seconds == 0 || qh7.r1(message).ttl_seconds > 60)) {
            return (z || !(message instanceof TLRPC.TL_message) || (!((qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) || (qh7.r1(message) instanceof TLRPC.TL_messageMediaDocument)) || qh7.r1(message).ttl_seconds == 0)) && i0(message) != -1;
        }
        return false;
    }

    public static ArrayList v0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i6);
                if (messageEntity != null) {
                    arrayList3.add(messageEntity);
                }
            }
            byte b = 8;
            Collections.sort(arrayList3, new gm6(b));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            int i8 = 0;
            while (i7 < size2) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i7);
                if (messageEntity2.length > 0 && (i3 = messageEntity2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i9) + i9;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        v5c v5cVar = new v5c();
                        v5cVar.b = i9;
                        v5cVar.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            v5cVar.a = 256;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                v5cVar.a = b;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i4 = 16;
                                v5cVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                v5cVar.a = 1;
                                i4 = 1;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i4 = 2;
                                v5cVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i4 = 4;
                                v5cVar.a = 4;
                            } else {
                                b = 64;
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    v5cVar.a = 64;
                                    v5cVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    v5cVar.a = 64;
                                    v5cVar.d = messageEntity2;
                                } else {
                                    i4 = 128;
                                    v5cVar.a = 128;
                                    v5cVar.d = messageEntity2;
                                }
                            }
                            i4 = b;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            v5cVar.a = i4;
                        }
                        v5cVar.a = i4 & i;
                        arrayList4.add(v5cVar);
                        int i10 = i8 + 1;
                        iArr[i8] = i9;
                        i8 += 2;
                        iArr[i10] = min;
                    }
                }
                i7++;
                b = 8;
            }
            if (i8 != 0) {
                Arrays.sort(iArr, 0, i8);
                int i11 = 0;
                loop2: while (i11 < i8) {
                    int i12 = iArr[i11];
                    while (i11 < i8) {
                        int i13 = iArr[i11];
                        if (i13 == i12) {
                            i11++;
                        } else {
                            int size3 = arrayList4.size();
                            v5c v5cVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                v5c v5cVar3 = (v5c) arrayList4.get(i15);
                                if (v5cVar3.b <= i12 && v5cVar3.c >= i13) {
                                    if (v5cVar2 == null) {
                                        v5cVar2 = new v5c();
                                        v5cVar2.b = i12;
                                        v5cVar2.c = i13;
                                    }
                                    v5cVar2.a |= v5cVar3.a;
                                    TLRPC.MessageEntity messageEntity3 = v5cVar3.d;
                                    if (messageEntity3 != null && (v5cVar2.d == null || v5cVar3.b > i14)) {
                                        v5cVar2.d = messageEntity3;
                                        i14 = v5cVar3.b;
                                    }
                                }
                            }
                            if (v5cVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    v5c v5cVar4 = (v5c) y50.g(1, arrayList2);
                                    if (v5cVar4.c == v5cVar2.b && v5cVar4.a == v5cVar2.a && v5cVar4.d == v5cVar2.d) {
                                        v5cVar4.c = v5cVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(v5cVar2);
                            }
                            i5 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean w(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLObject tLObject) {
        TLRPC.User user = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
        TLRPC.Chat chat = tLObject instanceof TLRPC.Chat ? (TLRPC.Chat) tLObject : null;
        ArrayList<TLRPC.AttachMenuPeerType> arrayList = tL_attachMenuBot.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.AttachMenuPeerType attachMenuPeerType = arrayList.get(i);
            i++;
            TLRPC.AttachMenuPeerType attachMenuPeerType2 = attachMenuPeerType;
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeSameBotPM) && user != null && user.bot && user.id == tL_attachMenuBot.bot_id) {
                return true;
            }
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBotPM) && user != null && user.bot && user.id != tL_attachMenuBot.bot_id) {
                return true;
            }
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypePM) && user != null && !user.bot) {
                return true;
            }
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) && chat != null && !fh2.V(chat)) {
                return true;
            }
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && chat != null && fh2.V(chat)) {
                return true;
            }
        }
        return false;
    }

    public static String z0(TLRPC.InputStickerSet inputStickerSet) {
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetID) {
            return "id" + inputStickerSet.id + "access_hash" + inputStickerSet.access_hash;
        }
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetShortName) {
            return "short" + inputStickerSet.short_name;
        }
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) {
            return "empty";
        }
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetAnimatedEmoji) {
            return "animatedEmoji";
        }
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiGenericAnimations) {
            return "emojiGenericAnimations";
        }
        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses) {
            return "emojiChannelDefaultStatuses";
        }
        if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetDice)) {
            return inputStickerSet instanceof TLRPC.TL_inputStickerSetPremiumGifts ? "premiumGifts" : inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons ? "defaultTopicIcons" : inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses ? "emojiDefaultStatuses" : inputStickerSet instanceof TLRPC.TL_inputStickerSetTonGifts ? "tonGifts" : "null";
        }
        return "dice" + ((TLRPC.TL_inputStickerSetDice) inputStickerSet).emoticon;
    }

    public final void A() {
        if (this.A0[0]) {
            return;
        }
        if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
            O0(false, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:12|13|(3:15|16|(1:(2:19|20)(1:21))(1:22))(2:147|(1:149)(2:150|(19:152|153|24|(1:(1:(2:28|29)(1:30))(3:31|(2:33|34)|129))(2:130|(3:132|(2:134|34)|129)(7:135|(2:137|138)(2:140|(2:142|143)(3:144|(2:146|34)|129))|139|(1:(3:93|94|95)(3:38|39|(6:(1:42)(1:75)|43|(1:45)(1:(2:65|(1:67)(1:68))(2:69|(1:74)(1:73)))|(1:47)(1:63)|48|(2:50|(2:59|60)(3:(1:55)(1:58)|56|57))(2:61|62))(4:76|(1:78)(2:81|(2:83|(1:85)(1:86))(2:87|(1:92)(1:91)))|79|80)))(1:128)|(10:98|99|100|101|(4:103|(1:105)(1:115)|106|107)(4:116|(1:118)|119|120)|108|109|110|111|112)|39|(0)(0)))|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0))(1:(2:155|156)(1:157))))|23|24|(0)(0)|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x015d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01cc, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125 A[Catch: all -> 0x015d, TRY_ENTER, TryCatch #4 {all -> 0x015d, blocks: (B:103:0x0125, B:105:0x0130, B:106:0x0139, B:115:0x0136, B:118:0x014e), top: B:101:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0143 A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01cb, blocks: (B:100:0x0111, B:108:0x0197, B:111:0x01c6, B:116:0x0143, B:120:0x0160), top: B:99:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0092 A[Catch: Exception -> 0x0318, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02af A[Catch: Exception -> 0x0318, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(long j, int i, uw0 uw0Var) {
        Intent L;
        TLRPC.Chat O0;
        TLRPC.User user;
        TLRPC.User b22;
        String m;
        TLRPC.FileLocation fileLocation;
        String M0;
        String str;
        boolean z;
        TLRPC.FileLocation fileLocation2;
        Bitmap bitmap;
        int i3;
        PendingIntent pendingIntent;
        boolean z2 = true;
        if (i == 0) {
            try {
                L = L(j);
            } catch (Exception e) {
                e = e;
                rk4.g(e, z2);
                return;
            }
        } else {
            try {
                L = K(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                rk4.g(e, z2);
                return;
            }
        }
        Intent intent = L;
        if (intent == null) {
            if (uw0Var != null) {
                uw0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (im3.B(j)) {
            TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
            if (c1 == null) {
                if (uw0Var != null) {
                    uw0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
        } else if (im3.D(j)) {
            b22 = getMessagesController().b2(Long.valueOf(j));
        } else {
            if (!im3.y(j)) {
                if (uw0Var != null) {
                    uw0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            O0 = getMessagesController().O0(Long.valueOf(-j));
            user = null;
            if (user != null) {
                if (O0 == null) {
                    if (uw0Var != null) {
                        uw0Var.a(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                m = O0.title;
                TLRPC.ChatPhoto chatPhoto = O0.photo;
                if (chatPhoto != null) {
                    fileLocation = chatPhoto.photo_small;
                    TLRPC.FileLocation fileLocation3 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation3;
                }
                str = m;
                fileLocation2 = null;
            } else if (i == i2) {
                m = lvc.r(cq7.w1(this.currentAccount).b2(Long.valueOf(j)));
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    fileLocation = userProfilePhoto.photo_small;
                    TLRPC.FileLocation fileLocation32 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation32;
                }
                str = m;
                fileLocation2 = null;
            } else {
                if (lvc.B(user)) {
                    M0 = uo6.M0(2131745828, null);
                } else if (lvc.D(user)) {
                    M0 = uo6.M0(2131745463, null);
                } else {
                    m = h03.m(0, user.first_name, user.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                    if (userProfilePhoto2 != null) {
                        fileLocation = userProfilePhoto2.photo_small;
                        TLRPC.FileLocation fileLocation322 = fileLocation;
                        str = m;
                        fileLocation2 = fileLocation322;
                    }
                    str = m;
                    fileLocation2 = null;
                }
                str = M0;
                z = true;
                fileLocation2 = null;
                if (z) {
                    bitmap = null;
                } else {
                    if (fileLocation2 == null) {
                        bitmap = null;
                        if (Build.VERSION.SDK_INT >= 26) {
                            Intent intent2 = new Intent();
                            if (bitmap != null) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON", bitmap);
                            } else if (user != null) {
                                if (user.bot) {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_bot));
                                } else {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_user));
                                }
                            } else if (!fh2.T(O0) || O0.megagroup) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_group));
                            } else {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_channel));
                            }
                            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                            intent2.putExtra("android.intent.extra.shortcut.NAME", str);
                            intent2.putExtra("duplicate", false);
                            intent2.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
                            a.b.sendBroadcast(intent2);
                            return;
                        }
                        String str2 = i == 0 ? "sdid_" : "bdid_";
                        Context context = a.b;
                        b2b b2bVar = new b2b();
                        b2bVar.a = context;
                        b2bVar.b = str2 + j;
                        b2bVar.e = str;
                        b2bVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            b2bVar.h = IconCompat.c(bitmap);
                        } else if (user != null) {
                            if (user.bot) {
                                b2bVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                b2bVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!fh2.T(O0) || O0.megagroup) {
                            b2bVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            b2bVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (uw0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, uw0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(b2bVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = b2bVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        g2b.s(context2, b2bVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(mk4.M(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        rk4.g(th2, z2);
                        if (Build.VERSION.SDK_INT >= 26) {
                        }
                    }
                }
                if (!z || bitmap != null) {
                    int M = cn.M(58.0f);
                    Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    Canvas canvas = new Canvas(createBitmap);
                    if (z) {
                        le0 le0Var = new le0(0, user);
                        if (lvc.B(user)) {
                            le0Var.f(12);
                        } else {
                            le0Var.f(1);
                        }
                        le0Var.setBounds(0, 0, M, M);
                        le0Var.draw(canvas);
                        i3 = M;
                    } else {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        if (e2 == null) {
                            e2 = new Paint(1);
                            g2 = new RectF();
                        }
                        float width = M / bitmap.getWidth();
                        canvas.save();
                        canvas.scale(width, width);
                        e2.setShader(bitmapShader);
                        i3 = M;
                        g2.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                        canvas.drawRoundRect(g2, bitmap.getWidth(), bitmap.getHeight(), e2);
                        canvas.restore();
                    }
                    Drawable drawable = a.b.getResources().getDrawable(R.drawable.book_logo);
                    int M2 = cn.M(15.0f);
                    int i4 = i3 - M2;
                    int M3 = i4 - cn.M(2.0f);
                    int M4 = i4 - cn.M(2.0f);
                    drawable.setBounds(M3, M4, M3 + M2, M2 + M4);
                    drawable.draw(canvas);
                    canvas.setBitmap(null);
                    bitmap = createBitmap;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                }
            }
            z = false;
            if (z) {
            }
            if (!z) {
            }
            int M5 = cn.M(58.0f);
            Bitmap createBitmap2 = Bitmap.createBitmap(M5, M5, Bitmap.Config.ARGB_8888);
            createBitmap2.eraseColor(0);
            Canvas canvas2 = new Canvas(createBitmap2);
            if (z) {
            }
            Drawable drawable2 = a.b.getResources().getDrawable(R.drawable.book_logo);
            int M22 = cn.M(15.0f);
            int i42 = i3 - M22;
            int M32 = i42 - cn.M(2.0f);
            int M42 = i42 - cn.M(2.0f);
            drawable2.setBounds(M32, M42, M32 + M22, M22 + M42);
            drawable2.draw(canvas2);
            canvas2.setBitmap(null);
            bitmap = createBitmap2;
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }
        user = b22;
        O0 = null;
        if (user != null) {
        }
        z = false;
        if (z) {
        }
        if (!z) {
        }
        int M52 = cn.M(58.0f);
        Bitmap createBitmap22 = Bitmap.createBitmap(M52, M52, Bitmap.Config.ARGB_8888);
        createBitmap22.eraseColor(0);
        Canvas canvas22 = new Canvas(createBitmap22);
        if (z) {
        }
        Drawable drawable22 = a.b.getResources().getDrawable(R.drawable.book_logo);
        int M222 = cn.M(15.0f);
        int i422 = i3 - M222;
        int M322 = i422 - cn.M(2.0f);
        int M422 = i422 - cn.M(2.0f);
        drawable22.setBounds(M322, M422, M322 + M222, M222 + M422);
        drawable22.draw(canvas22);
        canvas22.setBitmap(null);
        bitmap = createBitmap22;
        if (Build.VERSION.SDK_INT >= 26) {
        }
    }

    public final void A1(int i, int i3, ArrayList arrayList, boolean z) {
        if (arrayList != null && i3 != 0) {
            ArrayList arrayList2 = this.h;
            arrayList2.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList3 = this.n;
            arrayList3.clear();
            arrayList2.addAll(arrayList);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ((TLRPC.TL_availableReaction) arrayList2.get(i4)).positionInList = i4;
                hashMap.put(((TLRPC.TL_availableReaction) arrayList2.get(i4)).reaction, (TLRPC.TL_availableReaction) arrayList2.get(i4));
                if (!((TLRPC.TL_availableReaction) arrayList2.get(i4)).inactive) {
                    arrayList3.add((TLRPC.TL_availableReaction) arrayList2.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            cn.g3(new i27(this, (byte) 8));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new r27(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            W0(false, Integer.valueOf(i));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final i57 i57Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            i57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: x47
                @Override // java.lang.Runnable
                public final void run() {
                    i57 i57Var2 = i57.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = i57Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? i57Var2.getMessagesController().d3 : (b == 3 || b == 7) ? v28.d3 : b == 2 ? i57Var2.getMessagesController().c3 : i57Var2.getMessagesController().b3;
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        int i7 = z4 ? 2 : b == 0 ? 3 : b == 1 ? 4 : b == 3 ? 6 : b == 5 ? 7 : b == 7 ? 8 : 5;
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i7).stepThis().dispose();
                        }
                        int i8 = 0;
                        while (i8 < size && i8 != i6) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i7);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i10 = i5;
                            if (i10 == 0) {
                                i10 = size - i9;
                            }
                            executeFast.bindInteger(9, i10);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i8 = i9 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (z5 || arrayList3.size() < i6) {
                            return;
                        }
                        sQLiteDatabase.beginTransaction();
                        while (i6 < arrayList3.size()) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                            i6++;
                        }
                        sQLiteDatabase.commitTransaction();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
            });
        } else {
            i57Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            cn.g3(new y47(i57Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.p0 || System.currentTimeMillis() - getUserConfig().j0 < 86400000) {
            return;
        }
        this.p0 = true;
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new f27(this, (byte) 5));
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        cn.g3(new l53((Object) this, i, (byte) 24));
        Utilities.d.b(new q27(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (this.w || Math.abs((System.currentTimeMillis() / 1000) - this.x) < 3600) {
            return;
        }
        W0(true, null);
    }

    public final boolean D0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayListArr[2].get(i);
            if (document2.id == document.id && document2.dc_id == document.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void D1(long j, long j3, TLRPC.DraftMessage draftMessage) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (draftMessage != null && (inputaicomposestyle = draftMessage.ai_style) != null) {
            H1(j, inputaicomposestyle);
        } else if (j3 == 0) {
            H1(j, null);
        }
    }

    public final void E(int i) {
        if (this.Z[i]) {
            return;
        }
        if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
            d1(i, true, false);
        }
    }

    public final boolean E0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            return (z && this.P.contains(Long.valueOf(j))) ? false : true;
        }
        return false;
    }

    public final void E1(e eVar, boolean z, int i, TLRPC.TL_messages_stickerSetInstallResultArchive tL_messages_stickerSetInstallResultArchive) {
        int size = tL_messages_stickerSetInstallResultArchive.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(tL_messages_stickerSetInstallResultArchive.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(v28.a1, tL_messages_stickerSetInstallResultArchive.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_stickerSetInstallResultArchive.sets;
        lnb lnbVar = new lnb(parentActivity);
        TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(0);
        boolean z2 = stickerSetCovered.set.masks;
        ef efVar = lnbVar.a;
        if (z2) {
            lnbVar.d = true;
            efVar.V = uo6.M0(2131754084, null);
        } else {
            lnbVar.d = false;
            efVar.V = uo6.M0(2131754079, null);
        }
        lnbVar.c = new ArrayList(arrayList);
        lnbVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        lnbVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        f8c.X(textView, d7c.A6, null);
        textView.setGravity(eff.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cn.M(23.0f), cn.M(10.0f), cn.M(23.0f), 0);
        if (stickerSetCovered.set.masks) {
            textView.setText(uo6.M0(2131754085, null));
        } else {
            textView.setText(uo6.M0(2131754080, null));
        }
        linearLayout.addView(textView, eff.o(-2, -2));
        un9 un9Var = new un9(parentActivity, null);
        efVar.getContext();
        un9Var.setLayoutManager(new bi6(1, false));
        un9Var.setAdapter(new knb(lnbVar, parentActivity));
        un9Var.setVerticalScrollBarEnabled(false);
        un9Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        un9Var.setGlowColor(-657673);
        linearLayout.addView(un9Var, eff.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        lnbVar.g(uo6.M0(2131751964, null), new wfa((byte) 24));
        if (eVar2 != null) {
            lnbVar.j(uo6.M0(2131745051, null), new cka(lnbVar, (byte) 21));
        }
        eVar.showDialog(efVar);
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.q0 || System.currentTimeMillis() - getUserConfig().k0 < 86400000) {
            return;
        }
        this.q0 = true;
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetTonGifts();
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new f27(this, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e3 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02f4 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0308 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0329 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fb A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:3:0x0002, B:5:0x0007, B:6:0x0028, B:9:0x003d, B:10:0x00b2, B:13:0x00fe, B:16:0x0104, B:19:0x0109, B:20:0x0126, B:21:0x0131, B:23:0x0137, B:25:0x0152, B:27:0x017f, B:30:0x018d, B:32:0x0199, B:33:0x01ae, B:36:0x02ab, B:39:0x02c5, B:41:0x02e3, B:43:0x02f4, B:45:0x0308, B:47:0x0312, B:49:0x0316, B:51:0x0319, B:53:0x034f, B:55:0x031d, B:56:0x0322, B:60:0x0323, B:61:0x0328, B:62:0x0329, B:64:0x0331, B:66:0x0335, B:68:0x0338, B:70:0x0341, B:71:0x034c, B:73:0x0347, B:75:0x0358, B:76:0x035d, B:79:0x035e, B:80:0x0363, B:81:0x02fb, B:105:0x02a3, B:126:0x019e, B:128:0x01a4, B:133:0x0167, B:136:0x010f, B:138:0x0118, B:139:0x0123, B:140:0x011e, B:141:0x0364, B:142:0x0369, B:143:0x036a, B:144:0x036f, B:145:0x0044, B:147:0x004c, B:149:0x0052, B:150:0x0056, B:152:0x005c, B:155:0x007e, B:157:0x0084, B:159:0x0092, B:161:0x0095, B:164:0x009b, B:166:0x00a1, B:169:0x00a7, B:171:0x00ad), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(ArrayList arrayList, boolean z) {
        int i;
        TLRPC.Chat chat;
        TLRPC.User user;
        int i3;
        Bitmap bitmap;
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        Bitmap bitmap2;
        Canvas canvas;
        Bitmap bitmap3;
        ArrayList arrayList2 = arrayList;
        try {
            int i4 = 0;
            if (xwa.o == null) {
                xwa.o = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", xwa.o).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            if (z) {
                g2b.o(a.b);
            } else {
                List f = g2b.f(a.b);
                if (f != null && !f.isEmpty()) {
                    arrayList4.add("compose");
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        arrayList4.add("did3_" + qh7.F1(((TLRPC.TL_topPeer) arrayList2.get(i5)).peer));
                    }
                    for (int i6 = 0; i6 < f.size(); i6++) {
                        String str3 = ((b2b) f.get(i6)).b;
                        if (!arrayList4.remove(str3)) {
                            arrayList5.add(str3);
                        }
                        arrayList3.add(str3);
                    }
                    if (arrayList4.isEmpty() && arrayList5.isEmpty()) {
                        return;
                    }
                }
                if (!arrayList5.isEmpty()) {
                    g2b.p(a.b, arrayList5);
                }
            }
            Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            b2b b2bVar = new b2b();
            b2bVar.a = context;
            b2bVar.b = "compose";
            String str4 = 0;
            b2bVar.e = uo6.M0(2131747909, null);
            b2bVar.f = uo6.M0(2131747909, null);
            b2bVar.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            b2bVar.m = 0;
            b2bVar.c = new Intent[]{intent};
            if (TextUtils.isEmpty(b2bVar.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = b2bVar.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                g2b.n(a.b, b2bVar);
            } else {
                arrayList6.add(b2bVar);
                if (arrayList3.contains("compose")) {
                    g2b.A(a.b, arrayList6);
                } else {
                    g2b.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet = new HashSet(1);
            hashSet.add(b2);
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                Intent intent2 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long F1 = qh7.F1(((TLRPC.TL_topPeer) arrayList2.get(i7)).peer);
                if (im3.D(F1)) {
                    intent2.putExtra("userId", F1);
                    user = getMessagesController().b2(Long.valueOf(F1));
                    i = i7;
                    chat = str4;
                } else {
                    i = i7;
                    long j = -F1;
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
                    intent2.putExtra("chatId", j);
                    chat = O0;
                    user = str4;
                }
                if ((user == null || lvc.z(user)) && chat == null) {
                    i3 = i4;
                    bitmap = str4;
                } else if (user != null) {
                    str = h03.m(i4, user.first_name, user.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                    if (userProfilePhoto != null) {
                        fileLocation = userProfilePhoto.photo_small;
                        int i8 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + F1);
                        intent2.putExtra("dialogId", F1);
                        intent2.putExtra("hash", xwa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                getFileLoader().getClass();
                                bitmap2 = BitmapFactory.decodeFile(mk4.M(fileLocation, str4, true, true).toString());
                                if (bitmap2 != null) {
                                    try {
                                        int M = cn.M(48.0f);
                                        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                                        canvas = new Canvas(createBitmap);
                                        if (e2 == null) {
                                            try {
                                                e2 = new Paint(3);
                                                g2 = new RectF();
                                                Paint paint = new Paint(1);
                                                f2 = paint;
                                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                Path path = new Path();
                                                h2 = path;
                                                str2 = str;
                                                bitmap3 = createBitmap;
                                                try {
                                                    path.addCircle(M / 2, M / 2, (M / 2) - cn.M(2.0f), Path.Direction.CW);
                                                    h2.toggleInverseFillType();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = null;
                                                    rk4.g(th, true);
                                                    String str5 = "did3_" + F1;
                                                    if (TextUtils.isEmpty(str2)) {
                                                    }
                                                    Context context2 = a.b;
                                                    b2b b2bVar2 = new b2b();
                                                    b2bVar2.a = context2;
                                                    b2bVar2.b = str5;
                                                    b2bVar2.e = r1;
                                                    b2bVar2.f = r1;
                                                    b2bVar2.m = i + 1;
                                                    Intent[] intentArr2 = new Intent[1];
                                                    intentArr2[i8] = intent2;
                                                    b2bVar2.c = intentArr2;
                                                    if (xwa.s0) {
                                                    }
                                                    if (bitmap2 != null) {
                                                    }
                                                    if (z) {
                                                    }
                                                    arrayList2 = arrayList;
                                                    str4 = bitmap;
                                                    i4 = i3;
                                                    i7 = i + 1;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                str2 = str;
                                                bitmap = null;
                                                rk4.g(th, true);
                                                String str52 = "did3_" + F1;
                                                if (TextUtils.isEmpty(str2)) {
                                                }
                                                Context context22 = a.b;
                                                b2b b2bVar22 = new b2b();
                                                b2bVar22.a = context22;
                                                b2bVar22.b = str52;
                                                b2bVar22.e = r1;
                                                b2bVar22.f = r1;
                                                b2bVar22.m = i + 1;
                                                Intent[] intentArr22 = new Intent[1];
                                                intentArr22[i8] = intent2;
                                                b2bVar22.c = intentArr22;
                                                if (xwa.s0) {
                                                }
                                                if (bitmap2 != null) {
                                                }
                                                if (z) {
                                                }
                                                arrayList2 = arrayList;
                                                str4 = bitmap;
                                                i4 = i3;
                                                i7 = i + 1;
                                            }
                                        } else {
                                            str2 = str;
                                            bitmap3 = createBitmap;
                                        }
                                        g2.set(cn.M(2.0f), cn.M(2.0f), cn.M(46.0f), cn.M(46.0f));
                                        bitmap = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str2 = str;
                                        bitmap = str4;
                                    }
                                    try {
                                        canvas.drawBitmap(bitmap2, (Rect) null, g2, e2);
                                        canvas.drawPath(h2, f2);
                                        try {
                                            canvas.setBitmap(null);
                                        } catch (Exception unused) {
                                        }
                                        bitmap2 = bitmap3;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        rk4.g(th, true);
                                        String str522 = "did3_" + F1;
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        Context context222 = a.b;
                                        b2b b2bVar222 = new b2b();
                                        b2bVar222.a = context222;
                                        b2bVar222.b = str522;
                                        b2bVar222.e = r1;
                                        b2bVar222.f = r1;
                                        b2bVar222.m = i + 1;
                                        Intent[] intentArr222 = new Intent[1];
                                        intentArr222[i8] = intent2;
                                        b2bVar222.c = intentArr222;
                                        if (xwa.s0) {
                                        }
                                        if (bitmap2 != null) {
                                        }
                                        if (z) {
                                        }
                                        arrayList2 = arrayList;
                                        str4 = bitmap;
                                        i4 = i3;
                                        i7 = i + 1;
                                    }
                                } else {
                                    str2 = str;
                                    bitmap = str4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str2 = str;
                                bitmap = str4;
                                bitmap2 = bitmap;
                            }
                        } else {
                            str2 = str;
                            bitmap = str4;
                            bitmap2 = bitmap;
                        }
                        String str5222 = "did3_" + F1;
                        String str6 = TextUtils.isEmpty(str2) ? " " : str2;
                        Context context2222 = a.b;
                        b2b b2bVar2222 = new b2b();
                        b2bVar2222.a = context2222;
                        b2bVar2222.b = str5222;
                        b2bVar2222.e = str6;
                        b2bVar2222.f = str6;
                        b2bVar2222.m = i + 1;
                        Intent[] intentArr2222 = new Intent[1];
                        intentArr2222[i8] = intent2;
                        b2bVar2222.c = intentArr2222;
                        if (xwa.s0) {
                            i3 = i8;
                            tu tuVar = new tu(i3);
                            tuVar.addAll(hashSet);
                            b2bVar2222.j = tuVar;
                        } else {
                            i3 = i8;
                        }
                        if (bitmap2 != null) {
                            b2bVar2222.h = IconCompat.c(bitmap2);
                        } else {
                            b2bVar2222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(b2bVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = b2bVar2222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            g2b.n(context3, b2bVar2222);
                        } else {
                            if (TextUtils.isEmpty(b2bVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr4 = b2bVar2222.c;
                            if (intentArr4 == null || intentArr4.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(b2bVar2222);
                            if (arrayList3.contains(str5222)) {
                                g2b.A(a.b, arrayList6);
                            } else {
                                g2b.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = str4;
                    int i82 = i4;
                    intent2.putExtra("currentAccount", this.currentAccount);
                    intent2.setAction("com.tmessages.openchat" + F1);
                    intent2.putExtra("dialogId", F1);
                    intent2.putExtra("hash", xwa.o);
                    intent2.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str52222 = "did3_" + F1;
                    if (TextUtils.isEmpty(str2)) {
                    }
                    Context context22222 = a.b;
                    b2b b2bVar22222 = new b2b();
                    b2bVar22222.a = context22222;
                    b2bVar22222.b = str52222;
                    b2bVar22222.e = str6;
                    b2bVar22222.f = str6;
                    b2bVar22222.m = i + 1;
                    Intent[] intentArr22222 = new Intent[1];
                    intentArr22222[i82] = intent2;
                    b2bVar22222.c = intentArr22222;
                    if (xwa.s0) {
                    }
                    if (bitmap2 != null) {
                    }
                    if (z) {
                    }
                } else {
                    String str7 = chat.title;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    if (chatPhoto != null) {
                        TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                        str = str7;
                        fileLocation = fileLocation2;
                        int i822 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + F1);
                        intent2.putExtra("dialogId", F1);
                        intent2.putExtra("hash", xwa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str522222 = "did3_" + F1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context222222 = a.b;
                        b2b b2bVar222222 = new b2b();
                        b2bVar222222.a = context222222;
                        b2bVar222222.b = str522222;
                        b2bVar222222.e = str6;
                        b2bVar222222.f = str6;
                        b2bVar222222.m = i + 1;
                        Intent[] intentArr222222 = new Intent[1];
                        intentArr222222[i822] = intent2;
                        b2bVar222222.c = intentArr222222;
                        if (xwa.s0) {
                        }
                        if (bitmap2 != null) {
                        }
                        if (z) {
                        }
                    } else {
                        str = str7;
                        fileLocation = str4;
                        int i8222 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + F1);
                        intent2.putExtra("dialogId", F1);
                        intent2.putExtra("hash", xwa.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str5222222 = "did3_" + F1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context2222222 = a.b;
                        b2b b2bVar2222222 = new b2b();
                        b2bVar2222222.a = context2222222;
                        b2bVar2222222.b = str5222222;
                        b2bVar2222222.e = str6;
                        b2bVar2222222.f = str6;
                        b2bVar2222222.m = i + 1;
                        Intent[] intentArr2222222 = new Intent[1];
                        intentArr2222222[i8222] = intent2;
                        b2bVar2222222.c = intentArr2222222;
                        if (xwa.s0) {
                        }
                        if (bitmap2 != null) {
                        }
                        if (z) {
                        }
                    }
                }
                arrayList2 = arrayList;
                str4 = bitmap;
                i4 = i3;
                i7 = i + 1;
            }
        } catch (Throwable unused2) {
        }
    }

    public final void F1(long j, long j3, d57 d57Var) {
        SharedPreferences l = bs1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (d57Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, d57Var.toString()).apply();
            this.U1.k(hash, d57Var);
        }
    }

    public final void G(long j, long j3, boolean z) {
        jv6 jv6Var = this.x1;
        jv6 jv6Var2 = (jv6) jv6Var.f(j);
        TLRPC.DraftMessage draftMessage = jv6Var2 != null ? (TLRPC.DraftMessage) jv6Var2.f(j3) : null;
        if (draftMessage != null) {
            if (z) {
                TLRPC.InputReplyTo inputReplyTo = draftMessage.reply_to;
                if (inputReplyTo != null) {
                    if (inputReplyTo.reply_to_msg_id == 0) {
                        return;
                    } else {
                        inputReplyTo.reply_to_msg_id = 0;
                    }
                }
                draftMessage.flags &= -2;
                V1(j, j3, draftMessage.message, draftMessage.entities, null, null, null, 0L, draftMessage.no_webpage, true, null);
                return;
            }
            jv6 jv6Var3 = (jv6) jv6Var.f(j);
            if (jv6Var3 != null) {
                jv6Var3.l(j3);
                if (jv6Var3.m() == 0) {
                    jv6Var.l(j);
                }
            }
            jv6 jv6Var4 = this.y1;
            jv6 jv6Var5 = (jv6) jv6Var4.f(j);
            if (jv6Var5 != null) {
                jv6Var5.l(j3);
                if (jv6Var5.m() == 0) {
                    jv6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().n5(null);
                getNotificationCenter().k(v28.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = k09.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = k09.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void G0(int i, boolean z) {
        if (!z) {
            TLMethod_messages_getArchivedStickers tLMethod_messages_getArchivedStickers = new TLMethod_messages_getArchivedStickers();
            tLMethod_messages_getArchivedStickers.limit = 0;
            tLMethod_messages_getArchivedStickers.masks = i == 1;
            tLMethod_messages_getArchivedStickers.emojis = i == 5;
            getConnectionsManager().sendRequest(tLMethod_messages_getArchivedStickers, new l52(this, i, (byte) 2));
            return;
        }
        int i3 = cq7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            G0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(v28.b1, Integer.valueOf(i));
        }
    }

    public final void G1(TLRPC.TL_emojiStatus tL_emojiStatus) {
        ArrayList<TLRPC.EmojiStatus>[] arrayListArr = this.I0;
        int i = 0;
        if (arrayListArr[0] != null) {
            long j = tL_emojiStatus.document_id;
            int i3 = 0;
            while (i3 < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i3) instanceof TLRPC.TL_emojiStatus) && ((TLRPC.TL_emojiStatus) arrayListArr[0].get(i3)).document_id == j) {
                    arrayListArr[0].remove(i3);
                    i3--;
                }
                i3++;
            }
            arrayListArr[0].add(0, tL_emojiStatus);
            while (arrayListArr[0].size() > 50) {
                pl4.v(1, arrayListArr[0]);
            }
            TL_account.TL_emojiStatuses tL_emojiStatuses = new TL_account.TL_emojiStatuses();
            tL_emojiStatuses.hash = this.H0[0];
            tL_emojiStatuses.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new hk4((Object) this, i, (Object) tL_emojiStatuses, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().n5(null);
            getNotificationCenter().k(v28.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        l();
        if (B0(inputaicomposestyle)) {
            inputaicomposestyle = null;
        }
        jv6 jv6Var = this.u1;
        if (k((TL_aicompose.inputAiComposeStyle) jv6Var.f(j), inputaicomposestyle)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (inputaicomposestyle == null) {
            jv6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            jv6Var.k(j, inputaicomposestyle);
            try {
                SerializedData serializedData = new SerializedData(inputaicomposestyle.getObjectSize());
                inputaicomposestyle.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(v28.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(v28.U0, new Object[0]);
        getNotificationCenter().k(v28.V0, new Object[0]);
        getNotificationCenter().k(v28.W0, new Object[0]);
        getNotificationCenter().k(v28.X0, new Object[0]);
        getMessagesStorage().a.b(new i27(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, m75 m75Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new i27(this, (byte) 16));
            return;
        }
        TLMethod_messages_getAttachMenuBots tLMethod_messages_getAttachMenuBots = new TLMethod_messages_getAttachMenuBots();
        tLMethod_messages_getAttachMenuBots.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(tLMethod_messages_getAttachMenuBots, new o34(this, m75Var, (byte) 27));
    }

    public final void I1(long j, TL_bots.BotInfo botInfo) {
        if (botInfo == null) {
            return;
        }
        this.B1.put(botInfo.user_id + "_" + j, botInfo);
        getMessagesStorage().a.b(new dp6((Object) this, (Object) botInfo, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (im3.n(((TLRPC.TL_topPeer) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(boolean z) {
        String string;
        long j;
        TLRPC.TL_emojiList tL_emojiList;
        Throwable th;
        SharedPreferences l = bs1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        if (z) {
            string = l.getString("profile", null);
            j = l.getLong("profile_last_check", 0L);
        } else {
            string = l.getString("group", null);
            j = l.getLong("group_last_check", 0L);
        }
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    if (z) {
                        this.P1 = tL_emojiList;
                    } else {
                        this.Q1 = tL_emojiList;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 == null) {
                    }
                    TLMethod_account_getDefaultProfilePhotoEmojis tLMethod_account_getDefaultProfilePhotoEmojis = new TLMethod_account_getDefaultProfilePhotoEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    getConnectionsManager().sendRequest(tLMethod_account_getDefaultProfilePhotoEmojis, new am1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                tL_emojiList = null;
                th = th3;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = e41.a;
            return;
        }
        TLMethod_account_getDefaultProfilePhotoEmojis tLMethod_account_getDefaultProfilePhotoEmojis2 = new TLMethod_account_getDefaultProfilePhotoEmojis();
        if (tL_emojiList2 != null) {
            tLMethod_account_getDefaultProfilePhotoEmojis2.hash = tL_emojiList2.hash;
        }
        getConnectionsManager().sendRequest(tLMethod_account_getDefaultProfilePhotoEmojis2, new am1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void J1(ps7 ps7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        if (ps7Var != null) {
            try {
                if (ps7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + ps7Var.a + " AND tid = " + ps7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + ps7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < message.id || qh7.r3(intValue) || qh7.r3(message.id)) {
                    SQLitePreparedStatement executeFast = ps7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    qh7.E5(message);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                    message.serializeToStream(nativeByteBuffer);
                    long j = ps7Var.b;
                    long j3 = ps7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, ps7Var.b);
                        executeFast.bindInteger(3, message.id);
                        executeFast.bindByteBuffer(4, nativeByteBuffer);
                    } else {
                        executeFast.bindLong(1, j3);
                        executeFast.bindInteger(2, message.id);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                    }
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    cn.g3(new u27(this, ps7Var, message));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!im3.D(j)) {
            return null;
        }
        intent.putExtra("botId", j);
        intent.putExtra("currentAccount", this.currentAccount);
        StringBuilder sb = new StringBuilder("com.tmessages.openshortcutbot");
        int i = OpenAttachedMenuBotReceiver.a;
        sb.append(j);
        intent.setAction(sb.toString());
        intent.addFlags(67108864);
        return intent;
    }

    public final void K0(long j, long j3, boolean z, int i, fm7 fm7Var) {
        if (z) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(j + "_" + j3);
            if (botInfo != null) {
                getNotificationCenter().k(v28.F0, botInfo, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new rg2(this, j, j3, fm7Var, i, (byte) 1));
    }

    public final void K1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new bh6((Object) this, (Object) tL_messages_stickerSet, (Object) str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (im3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (im3.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!im3.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final TL_bots.BotInfo L0(long j, long j3) {
        TL_bots.BotInfo botInfo;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = k09.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
            botInfo = null;
        } else {
            botInfo = TL_bots.BotInfo.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        }
        queryFinalized.dispose();
        return botInfo;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: k37
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                i57 i57Var = i57.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = i57Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = i57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    int i4 = 4;
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        i4 += ((TLRPC.StickerSetCovered) arrayList5.get(i5)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i4);
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList4.size() << 3) + 4);
                    nativeByteBuffer.writeInt32(arrayList5.size());
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((TLRPC.StickerSetCovered) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
                    }
                    nativeByteBuffer2.writeInt32(arrayList4.size());
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        nativeByteBuffer2.writeInt64(((Long) arrayList4.get(i7)).longValue());
                    }
                    executeFast2.bindInteger(1, z4 ? 2 : 1);
                    executeFast2.bindByteBuffer(2, nativeByteBuffer);
                    executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast2.bindInteger(4, i3);
                    executeFast2.bindLong(5, j3);
                    executeFast2.bindInteger(6, z3 ? 1 : 0);
                    executeFast2.bindInteger(7, z4 ? 1 : 0);
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        });
    }

    public final void M0(ps7 ps7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(ps7Var);
        byte b = 0;
        if (message != null) {
            getNotificationCenter().k(v28.I0, message, ps7Var);
        } else {
            getMessagesStorage().a.b(new r47(this, ps7Var, z, b));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new pl7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new TLMethod_messages_getAllDrafts(), new f27(this, (byte) 1));
    }

    public final void N1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) {
            return;
        }
        this.M.k(stickerSet.id, tL_messages_stickerSet);
        if (!TextUtils.isEmpty(tL_messages_stickerSet.set.short_name)) {
            this.R.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.K;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.id == tL_messages_stickerSet.set.id) {
                        arrayList.set(i3, tL_messages_stickerSet);
                    }
                }
            }
            i++;
        }
        long j = tL_messages_stickerSet.set.id;
        jv6 jv6Var = this.Q;
        if (jv6Var.d(j)) {
            jv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
        }
        Z1(tL_messages_stickerSet);
        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
        int i4 = stickerSet3.masks ? 1 : stickerSet3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(v28.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i, boolean z) {
        TLMethod_account_getChannelDefaultEmojiStatuses tLMethod_account_getChannelDefaultEmojiStatuses;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new iz1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            TLMethod_account_getRecentEmojiStatuses tLMethod_account_getRecentEmojiStatuses = new TLMethod_account_getRecentEmojiStatuses();
            tLMethod_account_getRecentEmojiStatuses.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getRecentEmojiStatuses;
        } else if (i == 1) {
            TLMethod_account_getDefaultEmojiStatuses tLMethod_account_getDefaultEmojiStatuses = new TLMethod_account_getDefaultEmojiStatuses();
            tLMethod_account_getDefaultEmojiStatuses.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getDefaultEmojiStatuses;
        } else {
            TLMethod_account_getChannelDefaultEmojiStatuses tLMethod_account_getChannelDefaultEmojiStatuses2 = new TLMethod_account_getChannelDefaultEmojiStatuses();
            tLMethod_account_getChannelDefaultEmojiStatuses2.hash = jArr[i];
            tLMethod_account_getChannelDefaultEmojiStatuses = tLMethod_account_getChannelDefaultEmojiStatuses2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getChannelDefaultEmojiStatuses, new f47(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(boolean z, boolean z2) {
        long j;
        TLMethod_messages_getFeaturedStickers tLMethod_messages_getFeaturedStickers;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        byte b = 1;
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new g47(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            TLMethod_messages_getFeaturedEmojiStickers tLMethod_messages_getFeaturedEmojiStickers = new TLMethod_messages_getFeaturedEmojiStickers();
            j = jArr[1];
            tLMethod_messages_getFeaturedEmojiStickers.hash = j;
            tLMethod_messages_getFeaturedStickers = tLMethod_messages_getFeaturedEmojiStickers;
        } else {
            TLMethod_messages_getFeaturedStickers tLMethod_messages_getFeaturedStickers2 = new TLMethod_messages_getFeaturedStickers();
            j = jArr[0];
            tLMethod_messages_getFeaturedStickers2.hash = j;
            tLMethod_messages_getFeaturedStickers = tLMethod_messages_getFeaturedStickers2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getFeaturedStickers, new w47(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new w90(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            byte b = 0;
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                HashMap hashMap = this.F1;
                if (hashMap.get(str) != null) {
                    return;
                }
                if (z && this.G1.contains(str)) {
                    return;
                }
                hashMap.put(str, Boolean.TRUE);
                getMessagesStorage().a.b(new x27(this, str, b));
            }
        }
    }

    public final void P0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new ht6((Object) this, (Object) stickerSet, (byte) 21));
            return;
        }
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetID;
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new f27(this, (byte) 7));
    }

    public final void Q(TLRPC.InputStickerSet inputStickerSet, vwc vwcVar) {
        String z0 = z0(inputStickerSet);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(vwcVar);
            return;
        }
        arrayList.add(vwcVar);
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = inputStickerSet;
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new y27(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (this.r1 || !getUserConfig().Z) {
            return;
        }
        if (z) {
            if (this.q1) {
                return;
            }
            this.r1 = true;
            getMessagesStorage().a.b(new i27(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        TLMethod_contacts_getTopPeers tLMethod_contacts_getTopPeers = new TLMethod_contacts_getTopPeers();
        tLMethod_contacts_getTopPeers.hash = 0L;
        tLMethod_contacts_getTopPeers.bots_pm = false;
        tLMethod_contacts_getTopPeers.correspondents = true;
        tLMethod_contacts_getTopPeers.groups = false;
        tLMethod_contacts_getTopPeers.channels = false;
        tLMethod_contacts_getTopPeers.bots_inline = true;
        tLMethod_contacts_getTopPeers.bots_guestchat = true;
        tLMethod_contacts_getTopPeers.bots_app = true;
        tLMethod_contacts_getTopPeers.offset = 0;
        tLMethod_contacts_getTopPeers.limit = 20;
        getConnectionsManager().sendRequestTyped(tLMethod_contacts_getTopPeers, new oc((byte) 0), new m35((Object) this, (byte) 17));
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_topPeer) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsInline();
                tLMethod_contacts_resetTopPeerRating.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new jj2(b));
                getMessagesStorage().a.b(new b47(this, j, 1));
                getNotificationCenter().k(v28.V0, new Object[0]);
                return;
            }
        }
    }

    public final void R(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {u0(5)};
        z37 z37Var = new z37(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            z37Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        cn.g3(new ti5((Object) this, (Object) zArr, (Object) arrayListArr, (Object) z37Var, (byte) 26));
        cn.h3(new ht6((Object) zArr, (Object) z37Var, (byte) 20), 900L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, pl9 pl9Var, String str) {
        final boolean z;
        TLMethod_messages_search tLMethod_messages_search;
        if (im3.y(j)) {
            if (fh2.S(this.currentAccount, -j)) {
                z = true;
                if (e41.a) {
                    rk4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || im3.B(j)) {
                    c57 c57Var = new c57(this, i, j, i4, j3, i5, pl9Var, i3, i7, i6, z, i8);
                    qs7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(c57Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(c57Var);
                    return;
                }
                tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.limit = i;
                if (i4 == 0) {
                    tLMethod_messages_search.offset_id = i4;
                    tLMethod_messages_search.add_offset = -i;
                } else {
                    tLMethod_messages_search.offset_id = i3;
                }
                if (pl9Var != null) {
                    tLMethod_messages_search.flags |= 8;
                    tLMethod_messages_search.saved_reaction.add(pl9Var.g());
                }
                if (i5 != 0) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                } else if (i5 == 6) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (i5 == 7) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else if (i5 == 1) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (i5 == 2) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                } else if (i5 == 3) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (i5 == 4) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                } else if (i5 == 5) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterGif();
                } else if (i5 == 8) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPoll();
                }
                if (TextUtils.isEmpty(str)) {
                    tLMethod_messages_search.q = str;
                } else {
                    tLMethod_messages_search.q = "";
                }
                tLMethod_messages_search.peer = getMessagesController().n1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        tLMethod_messages_search.saved_peer_id = getMessagesController().n1(j3);
                        tLMethod_messages_search.flags |= 4;
                    } else {
                        tLMethod_messages_search.top_msg_id = (int) j3;
                        tLMethod_messages_search.flags |= 2;
                    }
                }
                if (tLMethod_messages_search.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_search, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: q47
                    public final /* synthetic */ long b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ byte d;
                    public final /* synthetic */ int e;
                    public final /* synthetic */ int f;
                    public final /* synthetic */ long g;
                    public final /* synthetic */ int h;
                    public final /* synthetic */ int i;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.i = i8;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            i57 i57Var = i57.this;
                            cq7 messagesController = i57Var.getMessagesController();
                            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                            long j4 = this.b;
                            messagesController.v4(arrayList2, j4);
                            ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            i57Var.x1(messages_messages, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (e41.a) {
        }
        if (i6 == 0) {
        }
        tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = i;
        if (i4 == 0) {
        }
        if (pl9Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        tLMethod_messages_search.peer = getMessagesController().n1(j);
        if (j3 != 0) {
        }
        if (tLMethod_messages_search.peer != null) {
        }
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((qh7) arrayList.get(i4)).i1()) {
                this.g1.add((qh7) arrayList.remove(i4));
                i4--;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.d1;
            if (i5 >= arrayList2.size()) {
                break;
            }
            if (i == ((qh7) arrayList2.get(i5)).i1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((qh7) this.e1.get(i3)).i1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (((java.lang.System.currentTimeMillis() / 1000) - r0[1].longValue()) > 1800) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList S() {
        boolean z = this.K0[1];
        ArrayList[] arrayListArr = this.I0;
        if (z) {
            if (arrayListArr[1] != null) {
                Long[] lArr = this.J0;
                if (lArr[1] != null) {
                }
            }
            O(1, false);
        } else {
            O(1, true);
        }
        return arrayListArr[1];
    }

    public final void S0() {
        if (this.j1 || this.P0 != 0) {
            return;
        }
        boolean[] zArr = this.b1;
        if (zArr[0] && this.R0 == 0 && zArr[1]) {
            return;
        }
        int i = this.i1;
        this.i1 = this.c1.size();
        this.j1 = true;
        b2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
        this.i1 = i;
    }

    public final void S1(long j) {
        byte b = 0;
        for (int i = 0; i < this.m1.size(); i++) {
            if (((TLRPC.TL_topPeer) this.m1.get(i)).peer.user_id == j) {
                this.m1.remove(i);
                getNotificationCenter().k(v28.U0, new Object[0]);
                TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryCorrespondents();
                tLMethod_contacts_resetTopPeerRating.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new b47(this, j, b));
                getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new jj2(b));
                return;
            }
        }
    }

    public final String T() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = cq7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
        }
        this.s = string;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r5v12, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r7v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    public final ArrayList T0(long j, long j3, ArrayList arrayList, boolean z) {
        Object join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList arrayList4 = new ArrayList(arrayList);
            if (j3 != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Integer num = (Integer) arrayList.get(i);
                    if (join.length() != 0) {
                        join.append(",");
                    }
                    join.append(num);
                }
            } else {
                join = TextUtils.join(",", arrayList);
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            int i3 = 1;
            long j4 = getUserConfig().n;
            ?? r10 = 0;
            ?? queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                ?? byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != 0) {
                    ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        qs7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i3 = 1;
            }
            queryFinalized.dispose();
            if (arrayList4.isEmpty()) {
                charSequence = ",";
            } else {
                SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                Locale locale = Locale.US;
                charSequence = ",";
                ?? r11 = 0;
                ?? queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data FROM chat_pinned_v2 WHERE uid = " + j + " AND mid IN (" + TextUtils.join(charSequence, arrayList4) + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r11);
                    if (byteBufferValue2 != 0) {
                        ?? TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                            TLdeserialize2.readAttachPath(byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            qs7.d(TLdeserialize2, arrayList8, arrayList9, null);
                            arrayList5.add(TLdeserialize2);
                            arrayList4.remove(Integer.valueOf(TLdeserialize2.id));
                        }
                        byteBufferValue2.reuse();
                    }
                    r11 = 0;
                }
                queryFinalized2.dispose();
            }
            if (arrayList4.isEmpty()) {
                arrayList2 = arrayList9;
            } else if (j3 != 0) {
                TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                tLMethod_channels_getMessages.channel = getMessagesController().j1(j3);
                tLMethod_channels_getMessages.id = cq7.m1(arrayList4);
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new n27(this, j3, j, arrayList4));
            } else {
                arrayList2 = arrayList9;
                TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                tLMethod_messages_getMessages.id = cq7.m1(arrayList4);
                getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new rl7((Object) this, j, (Object) arrayList4, (byte) 4));
            }
            if (arrayList5.isEmpty()) {
                return null;
            }
            if (!arrayList8.isEmpty()) {
                getMessagesStorage().m0(arrayList8, arrayList6, false);
            }
            if (arrayList2.isEmpty()) {
                arrayList3 = arrayList7;
            } else {
                arrayList3 = arrayList7;
                getMessagesStorage().R(TextUtils.join(charSequence, arrayList2), arrayList3);
            }
            if (z) {
                return n(arrayList5, arrayList6, arrayList3, true, true);
            }
            n(arrayList5, arrayList6, arrayList3, true, false);
            return null;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new u25(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(v28.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final TLRPC.DraftMessage U(long j, long j3) {
        jv6 jv6Var = (jv6) this.x1.f(j);
        if (jv6Var == null) {
            return null;
        }
        return (TLRPC.DraftMessage) jv6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        jv6 jv6Var = this.t1;
        if (jv6Var.h(j) >= 0) {
            return;
        }
        jv6Var.k(j, Boolean.TRUE);
        final TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.peer = getMessagesController().n1(j);
        tLMethod_messages_search.limit = 40;
        tLMethod_messages_search.offset_id = i;
        tLMethod_messages_search.q = "";
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPinned();
        getConnectionsManager().sendRequest(tLMethod_messages_search, new RequestDelegate() { // from class: j47
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                jv6 jv6Var2;
                i57 i57Var = i57.this;
                i57Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof TLRPC.messages_Messages;
                int i5 = i3;
                if (z2) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    jv6 jv6Var3 = new jv6();
                    for (int i6 = 0; i6 < messages_messages.users.size(); i6++) {
                        TLRPC.User user = messages_messages.users.get(i6);
                        jv6Var3.k(user.id, user);
                    }
                    jv6 jv6Var4 = new jv6();
                    for (int i7 = 0; i7 < messages_messages.chats.size(); i7++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i7);
                        jv6Var4.k(chat.id, chat);
                    }
                    i57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                    i57Var.getMessagesController().p4(messages_messages.users, false);
                    i57Var.getMessagesController().i4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Message message = messages_messages.messages.get(i8);
                        if ((message instanceof TLRPC.TL_messageService) || (message instanceof TLRPC.TL_messageEmpty)) {
                            jv6Var2 = jv6Var4;
                        } else {
                            arrayList.add(Integer.valueOf(message.id));
                            jv6Var2 = jv6Var4;
                            hashMap.put(Integer.valueOf(message.id), new qh7(i57Var.currentAccount, message, jv6Var3, jv6Var2, false, false));
                        }
                        i8++;
                        jv6Var4 = jv6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = messages_messages.messages.size() >= tLMethod_messages_search.limit ? 0 : 1;
                    i4 = Math.max(messages_messages.count, messages_messages.messages.size());
                    z = r5;
                } else {
                    if (i5 != 0) {
                        arrayList.add(Integer.valueOf(i5));
                    } else {
                        r5 = 0;
                    }
                    i4 = r5;
                    z = false;
                }
                qs7 messagesStorage = i57Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.i2(j3, arrayList, true, i4, i, z, hashMap);
                cn.g3(new g37(i57Var, j3, (byte) 3));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        boolean z;
        boolean z2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.M.f(tL_messages_stickerSet.set.id);
        String str = (String) this.V.f(tL_messages_stickerSet.set.id);
        if (str != null) {
            this.U.put(str, tL_messages_stickerSet);
            K1(str, tL_messages_stickerSet, (int) (System.currentTimeMillis() / 1000));
        }
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.R.get(tL_messages_stickerSet.set.short_name);
        }
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.Q.f(tL_messages_stickerSet.set.id);
            if (tL_messages_stickerSet2 != null) {
                z = true;
                if (tL_messages_stickerSet2 == null) {
                    if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                        tL_messages_stickerSet2.documents = tL_messages_stickerSet.documents;
                        tL_messages_stickerSet2.packs = tL_messages_stickerSet.packs;
                        tL_messages_stickerSet2.set = tL_messages_stickerSet.set;
                        cn.g3(new e27(this, tL_messages_stickerSet, (byte) 2));
                        z2 = true;
                    } else {
                        jv6 jv6Var = new jv6();
                        int size = tL_messages_stickerSet.documents.size();
                        for (int i = 0; i < size; i++) {
                            TLRPC.Document document = tL_messages_stickerSet.documents.get(i);
                            jv6Var.k(document.id, document);
                        }
                        int size2 = tL_messages_stickerSet2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            TLRPC.Document document2 = (TLRPC.Document) jv6Var.f(tL_messages_stickerSet2.documents.get(i3).id);
                            if (document2 != null) {
                                tL_messages_stickerSet2.documents.set(i3, document2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new e27(this, tL_messages_stickerSet2, (byte) 3));
                            return;
                        }
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        int i4 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                        ArrayList[] arrayListArr = this.K;
                        ArrayList arrayList = arrayListArr[i4];
                        int[] iArr = this.c0;
                        int i5 = iArr[i4];
                        long[] jArr = this.b0;
                        O1(i4, i5, jArr[i4], arrayList);
                        if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                            O1(4, iArr[4], jArr[4], arrayListArr[4]);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (tL_messages_stickerSet2 == null) {
        }
    }

    public final d57 V(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                d57 d57Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                d57 d57Var2 = new d57();
                                d57Var2.a = split[0];
                                d57Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    d57Var2.c = Integer.parseInt(split2[0]) != 0;
                                    d57Var2.d = Float.parseFloat(split2[1]);
                                    d57Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    d57Var2.c = Integer.parseInt(split[4]) != 0;
                                    d57Var2.d = 0.0f;
                                    d57Var2.e = 1.0f;
                                }
                                d57Var = d57Var2;
                            }
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                if (d57Var != null) {
                    this.U1.k(Long.parseLong(key), d57Var);
                }
            }
            this.T1 = true;
        }
        return (d57) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new i27(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new TLMethod_help_getPremiumPromo(), new f27(this, (byte) 8));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0240, code lost:
    
        if (r13.b == r14.b) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0256, code lost:
    
        if (r0.rejected == r9.rejected) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01f4, code lost:
    
        if (r0.reply_to_msg_id == r9.reply_to_msg_id) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if ((r13 == r14 ? true : (r13 == null || r14 == null) ? false : android.text.TextUtils.equals(w1a.h(r13, null), w1a.h(r14, null))) != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0209, code lost:
    
        if (r0.story_id != r9.story_id) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(long j, long j3, CharSequence charSequence, ArrayList arrayList, TLRPC.Message message, lx1 lx1Var, TLRPC.SuggestedPost suggestedPost, long j4, boolean z, boolean z2, TL_iv.RichMessage richMessage) {
        TLRPC.Message message2;
        int i;
        TLRPC.InputReplyTo inputReplyTo;
        boolean equals;
        TLRPC.Message message3 = (getMessagesController().z2(j) && j3 == 0) ? null : message;
        TLRPC.DraftMessage tL_draftMessageEmpty = (TextUtils.isEmpty(charSequence) && message3 == null && richMessage == null) ? new TLRPC.TL_draftMessageEmpty() : new TLRPC.TL_draftMessage();
        tL_draftMessageEmpty.rich_message = richMessage;
        tL_draftMessageEmpty.date = (int) (System.currentTimeMillis() / 1000);
        tL_draftMessageEmpty.message = charSequence == null ? "" : charSequence.toString();
        tL_draftMessageEmpty.no_webpage = z;
        if (j4 != 0) {
            tL_draftMessageEmpty.flags |= 128;
            tL_draftMessageEmpty.effect = j4;
        }
        if (message3 != null) {
            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
            tL_draftMessageEmpty.reply_to = tL_inputReplyToMessage;
            tL_draftMessageEmpty.flags |= 16;
            tL_inputReplyToMessage.reply_to_msg_id = message3.id;
            if (lx1Var != null) {
                boolean z3 = lx1Var.m;
                if (z3) {
                    ArrayList arrayList2 = lx1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        tL_draftMessageEmpty.reply_to.quote_rich = new ArrayList<>(lx1Var.n);
                        TLRPC.InputReplyTo inputReplyTo2 = tL_draftMessageEmpty.reply_to;
                        inputReplyTo2.flags |= 16;
                        inputReplyTo2.quote_offset = z3 ? lx1Var.o : lx1Var.b;
                    }
                } else {
                    String str = lx1Var.i;
                    tL_inputReplyToMessage.quote_text = str;
                    if (str != null) {
                        tL_inputReplyToMessage.flags |= 20;
                        tL_inputReplyToMessage.quote_offset = lx1Var.b;
                    }
                    ArrayList<TLRPC.MessageEntity> arrayList3 = lx1Var.j;
                    tL_inputReplyToMessage.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        tL_draftMessageEmpty.reply_to.quote_entities = new ArrayList<>(tL_draftMessageEmpty.reply_to.quote_entities);
                        tL_draftMessageEmpty.reply_to.flags |= 8;
                    }
                }
                qh7 qh7Var = lx1Var.a;
                if (qh7Var != null && qh7Var.k != null) {
                    TLRPC.Peer C1 = getMessagesController().C1(j);
                    TLRPC.Peer peer = lx1Var.a.k.peer_id;
                    if (!qh7.J5(C1, peer)) {
                        TLRPC.InputReplyTo inputReplyTo3 = tL_draftMessageEmpty.reply_to;
                        inputReplyTo3.flags |= 2;
                        inputReplyTo3.reply_to_peer_id = getMessagesController().q1(peer);
                    }
                }
            } else if (j != qh7.E0(message3)) {
                TLRPC.InputReplyTo inputReplyTo4 = tL_draftMessageEmpty.reply_to;
                inputReplyTo4.flags |= 2;
                inputReplyTo4.reply_to_peer_id = getMessagesController().q1(getMessagesController().C1(qh7.E0(message3)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_draftMessageEmpty.entities = arrayList;
            tL_draftMessageEmpty.flags |= 8;
        }
        TLRPC.Chat O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(-j));
        if (fh2.p0(O0) && fh2.A(this.currentAccount, O0, 24)) {
            tL_draftMessageEmpty.flags |= 16;
            TLRPC.InputReplyTo inputReplyTo5 = tL_draftMessageEmpty.reply_to;
            if (inputReplyTo5 == null) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_draftMessageEmpty.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = getMessagesController().n1(j3);
            } else {
                inputReplyTo5.monoforum_peer_id = getMessagesController().n1(j3);
                tL_draftMessageEmpty.reply_to.flags |= 32;
            }
        }
        if (suggestedPost != null) {
            tL_draftMessageEmpty.suggested_post = suggestedPost;
        }
        jv6 jv6Var = (jv6) this.x1.f(j);
        TLRPC.DraftMessage draftMessage = jv6Var == null ? null : (TLRPC.DraftMessage) jv6Var.f(j3);
        if (!z2) {
            if (draftMessage == null) {
                message2 = message3;
                if (TextUtils.isEmpty(tL_draftMessageEmpty.message) && (((inputReplyTo = tL_draftMessageEmpty.reply_to) == null || inputReplyTo.reply_to_msg_id == 0) && tL_draftMessageEmpty.effect == 0 && tL_draftMessageEmpty.rich_message == null && tL_draftMessageEmpty.suggested_post == null)) {
                    return;
                }
            } else if (draftMessage.message.equals(tL_draftMessageEmpty.message)) {
                TLRPC.InputReplyTo inputReplyTo6 = draftMessage.reply_to;
                TLRPC.InputReplyTo inputReplyTo7 = tL_draftMessageEmpty.reply_to;
                if (inputReplyTo6 != inputReplyTo7) {
                    boolean z4 = inputReplyTo6 instanceof TLRPC.TL_inputReplyToMessage;
                    if (z4 == (inputReplyTo7 instanceof TLRPC.TL_inputReplyToMessage)) {
                        if (z4) {
                            if (qh7.I5(inputReplyTo6.reply_to_peer_id, inputReplyTo7.reply_to_peer_id) && TextUtils.equals(inputReplyTo6.quote_text, inputReplyTo7.quote_text)) {
                                ArrayList<TL_iv.RichText> arrayList4 = inputReplyTo6.quote_rich;
                                if (arrayList4 != null || inputReplyTo7.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList5 = inputReplyTo7.quote_rich;
                                }
                            }
                        } else if (inputReplyTo6 instanceof TLRPC.TL_inputReplyToStory) {
                            if (qh7.I5(inputReplyTo6.peer, inputReplyTo7.peer)) {
                            }
                        }
                    }
                }
                TLRPC.SuggestedPost suggestedPost2 = draftMessage.suggested_post;
                TLRPC.SuggestedPost suggestedPost3 = tL_draftMessageEmpty.suggested_post;
                if (suggestedPost2 == suggestedPost3) {
                    message2 = message3;
                } else if ((suggestedPost2 == null) == (suggestedPost3 == null)) {
                    TL_stars.StarsAmount starsAmount = suggestedPost2.price;
                    TL_stars.StarsAmount starsAmount2 = suggestedPost3.price;
                    jl m = jl.m(starsAmount);
                    jl m2 = jl.m(starsAmount2);
                    if (m != m2) {
                        if (m == null || m2 == null || m.a != m2.a) {
                            message2 = message3;
                        } else {
                            message2 = message3;
                        }
                        if (suggestedPost2.schedule_date == suggestedPost3.schedule_date) {
                            if (suggestedPost2.accepted == suggestedPost3.accepted) {
                            }
                        }
                    }
                }
                TL_iv.RichMessage richMessage2 = draftMessage.rich_message;
                TL_iv.RichMessage richMessage3 = tL_draftMessageEmpty.rich_message;
                if (richMessage2 == richMessage3) {
                    equals = true;
                } else {
                    if ((richMessage2 == null) == (richMessage3 == null)) {
                        try {
                            SerializedData serializedData = new SerializedData(richMessage2.getObjectSize());
                            SerializedData serializedData2 = new SerializedData(richMessage3.getObjectSize());
                            richMessage2.serializeToStream(serializedData);
                            richMessage3.serializeToStream(serializedData2);
                            equals = Arrays.equals(serializedData.toByteArray(), serializedData2.toByteArray());
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                    equals = false;
                }
                if (equals && draftMessage.no_webpage == tL_draftMessageEmpty.no_webpage && draftMessage.effect == tL_draftMessageEmpty.effect) {
                    return;
                }
            }
            W1(j, j3, tL_draftMessageEmpty, message2, false);
            if (j3 != 0 || fh2.c0(O0) || fh2.p0(O0)) {
                if (im3.B(j)) {
                    TLMethod_messages_saveDraft tLMethod_messages_saveDraft = new TLMethod_messages_saveDraft();
                    tLMethod_messages_saveDraft.peer = getMessagesController().n1(j);
                    tLMethod_messages_saveDraft.message = tL_draftMessageEmpty.message;
                    tLMethod_messages_saveDraft.no_webpage = tL_draftMessageEmpty.no_webpage;
                    tLMethod_messages_saveDraft.reply_to = tL_draftMessageEmpty.reply_to;
                    tLMethod_messages_saveDraft.suggested_post = tL_draftMessageEmpty.suggested_post;
                    tLMethod_messages_saveDraft.entities = tL_draftMessageEmpty.entities;
                    TL_iv.RichMessage richMessage4 = tL_draftMessageEmpty.rich_message;
                    if (richMessage4 != null) {
                        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
                        tL_inputRichMessage.rtl = richMessage4.rtl;
                        tL_inputRichMessage.blocks = new ArrayList<>(richMessage4.blocks.size());
                        for (int i3 = 0; i3 < richMessage4.blocks.size(); i3++) {
                            tL_inputRichMessage.blocks.add(epa.x0(richMessage4.blocks.get(i3)));
                        }
                        ArrayList<TLRPC.Photo> arrayList6 = richMessage4.photos;
                        if (arrayList6 != null && !arrayList6.isEmpty()) {
                            for (int i4 = 0; i4 < richMessage4.photos.size(); i4++) {
                                TLRPC.Photo photo = richMessage4.photos.get(i4);
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tL_inputPhoto.id = photo.id;
                                tL_inputPhoto.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                if (bArr == null) {
                                    bArr = new byte[0];
                                }
                                tL_inputPhoto.file_reference = bArr;
                                tL_inputRichMessage.photos.add(tL_inputPhoto);
                            }
                            tL_inputRichMessage.flags |= 4;
                        }
                        ArrayList<TLRPC.Document> arrayList7 = richMessage4.documents;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            for (int i5 = 0; i5 < richMessage4.documents.size(); i5++) {
                                TLRPC.Document document = richMessage4.documents.get(i5);
                                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                tL_inputDocument.id = document.id;
                                tL_inputDocument.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                if (bArr2 == null) {
                                    bArr2 = new byte[0];
                                }
                                tL_inputDocument.file_reference = bArr2;
                                tL_inputRichMessage.documents.add(tL_inputDocument);
                            }
                            tL_inputRichMessage.flags |= 8;
                        }
                        tLMethod_messages_saveDraft.rich_message = tL_inputRichMessage;
                    }
                    if ((tL_draftMessageEmpty.flags & 128) != 0) {
                        tLMethod_messages_saveDraft.effect = tL_draftMessageEmpty.effect;
                        tLMethod_messages_saveDraft.flags |= 128;
                    }
                    i = 0;
                    getConnectionsManager().sendRequest(tLMethod_messages_saveDraft, new jj2(0 == true ? 1 : 0));
                } else {
                    i = 0;
                }
                getMessagesController().n5(null);
                getNotificationCenter().k(v28.r, new Object[i]);
            }
            return;
        }
        message2 = message3;
        W1(j, j3, tL_draftMessageEmpty, message2, false);
        if (j3 != 0) {
        }
        if (im3.B(j)) {
        }
        getMessagesController().n5(null);
        getNotificationCenter().k(v28.r, new Object[i]);
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i);
            int size2 = tL_messages_stickerSet.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i3);
                if (!tL_stickerPack.documents.isEmpty() && TextUtils.equals(tL_stickerPack.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(tL_stickerPack.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new i27(this, (byte) 15));
            return;
        }
        TLMethod_messages_getAvailableReactions tLMethod_messages_getAvailableReactions = new TLMethod_messages_getAvailableReactions();
        tLMethod_messages_getAvailableReactions.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(tLMethod_messages_getAvailableReactions, new f27(this, (byte) 4));
    }

    public final void W1(final long j, final long j3, TLRPC.DraftMessage draftMessage, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        TLRPC.InputReplyTo inputReplyTo;
        TLRPC.Chat O0;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(draftMessage.message)) {
            TLRPC.InputReplyTo inputReplyTo2 = draftMessage.reply_to;
            if (inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage) {
                ((TLRPC.TL_inputReplyToMessage) inputReplyTo2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cq7 messagesController = getMessagesController();
        jv6 jv6Var = this.x1;
        jv6 jv6Var2 = this.y1;
        if (draftMessage == null || (draftMessage instanceof TLRPC.TL_draftMessageEmpty)) {
            jv6 jv6Var3 = (jv6) jv6Var.f(j);
            if (jv6Var3 != null) {
                jv6Var3.l(j3);
                if (jv6Var3.m() == 0) {
                    jv6Var.l(j);
                }
            }
            jv6 jv6Var4 = (jv6) jv6Var2.f(j);
            if (jv6Var4 != null) {
                jv6Var4.l(j3);
                if (jv6Var4.m() == 0) {
                    jv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = k09.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = k09.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            jv6 jv6Var5 = messagesController.W;
            TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var5.f(j);
            if (dialog != null && dialog.top_message == 0) {
                jv6Var5.l(dialog.id);
                messagesController.y.remove(dialog);
            }
        } else {
            jv6 jv6Var6 = (jv6) jv6Var.f(j);
            if (jv6Var6 == null) {
                jv6Var6 = new jv6();
                jv6Var.k(j, jv6Var6);
            }
            jv6Var6.k(j3, draftMessage);
            if (j3 == 0) {
                messagesController.k4(j, draftMessage);
            }
            try {
                SerializedData serializedData = new SerializedData(draftMessage.getObjectSize());
                draftMessage.serializeToStream(serializedData);
                if (j3 == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        jv6 jv6Var7 = (jv6) jv6Var2.f(j);
        TLRPC.User user = null;
        if (message != null || draftMessage == null || draftMessage.reply_to == null) {
            if (draftMessage != null && draftMessage.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        } else {
            if (jv6Var7 != null) {
                message2 = (TLRPC.Message) jv6Var7.f(j3);
            }
            message2 = message;
        }
        if (message2 == null) {
            if (jv6Var7 != null) {
                jv6Var7.l(j3);
                if (jv6Var7.m() == 0) {
                    jv6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = k09.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (jv6Var7 == null) {
                jv6Var7 = new jv6();
                jv6Var2.k(j, jv6Var7);
            }
            jv6Var7.k(j3, message2);
            try {
                SerializedData serializedData2 = new SerializedData(message2.getObjectSize());
                message2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (draftMessage != null && (inputReplyTo = draftMessage.reply_to) != null && inputReplyTo.reply_to_msg_id != 0 && (message2 == null || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    final long m = (inputReplyTo.flags & 2) != 0 ? im3.m(inputReplyTo.reply_to_peer_id) : j;
                    if (im3.D(m)) {
                        user = getMessagesController().b2(Long.valueOf(m));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-m));
                    }
                    if (user != null || O0 != null) {
                        final long j4 = fh2.T(O0) ? O0.id : 0L;
                        final int i = draftMessage.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: u47
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final i57 i57Var = i57.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = i57Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, i57Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            jv6 jv6Var8 = new jv6();
                                            jv6 jv6Var9 = new jv6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, i57Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            qs7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        qs7.c(message3, jv6Var8, jv6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                i57Var.getMessagesStorage().p(e4, true);
                                            }
                                            i57Var.getMessagesStorage().N0(jv6Var8, jv6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (message4 != null) {
                                        cn.g3(new g60((Object) i57Var, j6, j7, (Object) message4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                        tLMethod_messages_getMessages.id.add(cq7.l1(i3));
                                        final byte b = 1;
                                        i57Var.getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new RequestDelegate() { // from class: i37
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (b) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                cn.g3(new g60((Object) i57Var, j6, j7, (Object) message6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                cn.g3(new g60((Object) i57Var, j6, j7, (Object) message7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                                    tLMethod_channels_getMessages.channel = i57Var.getMessagesController().j1(j8);
                                    tLMethod_channels_getMessages.id.add(cq7.l1(i3));
                                    final byte b3 = 0;
                                    i57Var.getConnectionsManager().sendRequest(tLMethod_channels_getMessages, new RequestDelegate() { // from class: i37
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            TLRPC.Message message6;
                                            TLRPC.Message message7;
                                            switch (b3) {
                                                case 0:
                                                    if (tL_error == null) {
                                                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                        if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                            cn.g3(new g60((Object) i57Var, j6, j7, (Object) message6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (tL_error == null) {
                                                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                        if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                            cn.g3(new g60((Object) i57Var, j6, j7, (Object) message7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    rk4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(v28.Y0, Long.valueOf(j));
            }
        }
    }

    public final void X(String[] strArr, String str, boolean z, f57 f57Var, boolean z2) {
        Y(strArr, str, z, f57Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final f57 f57Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            f57Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(s24.i);
            getMessagesStorage().a.b(new Runnable() { // from class: r37
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0168  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x017b  */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v2 */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r6v8, types: [org.telegram.SQLite.SQLiteCursor] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    ArrayList arrayList2;
                    String str2;
                    SQLiteCursor queryFinalized;
                    i57 i57Var = i57.this;
                    String[] strArr2 = strArr;
                    f57 f57Var2 = f57Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = i57Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
                            if (arrayList2.next()) {
                                str3 = arrayList2.stringValue(0);
                            }
                            arrayList2.dispose();
                            if (str3 != null) {
                                z6 = true;
                            }
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList3;
                        }
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        rk4.g(e, true);
                        Collections.sort(arrayList2, new u25(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        cn.g3(new ti5((Object) i57Var, (Object) strArr2, (Object) f57Var2, (Object) arrayList3, (byte) 27));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = s24.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((q24) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        e57 e57Var = new e57();
                                        e57Var.a = charSequence;
                                        e57Var.b = "";
                                        arrayList2.add(e57Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((e57) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = uo6.D0().S0(lowerCase, false, false);
                            if (!S0.equals(lowerCase)) {
                                lowerCase = S0;
                            }
                        }
                        StringBuilder sb = new StringBuilder(lowerCase);
                        int length = sb.length();
                        while (true) {
                            if (length <= 0) {
                                str2 = null;
                                break;
                            }
                            length--;
                            char charAt = (char) (sb.charAt(length) + 1);
                            sb.setCharAt(length, charAt);
                            if (charAt != 0) {
                                str2 = sb.toString();
                                break;
                            }
                        }
                        if (z) {
                            queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                e57 e57Var2 = new e57();
                                e57Var2.a = replace;
                                e57Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(e57Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new u25(arrayList, (byte) 2));
                    if (z2) {
                        cn.g3(new c47(f57Var2, arrayList2, str3, (byte) 1));
                    } else {
                        i57Var.R(arrayList2, num, z3, z5, new c47(f57Var2, arrayList2, str3, (byte) 0));
                    }
                }
            });
        }
    }

    public final void Y0(boolean z) {
        if (this.L1) {
            return;
        }
        if (!this.M1 || z) {
            final byte b = 0;
            final SharedPreferences l = bs1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = bs1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(X0(l));
            this.J1.addAll(X0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            TLMethod_messages_getRecentReactions tLMethod_messages_getRecentReactions = new TLMethod_messages_getRecentReactions();
            tLMethod_messages_getRecentReactions.hash = l.getLong("hash", 0L);
            tLMethod_messages_getRecentReactions.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getRecentReactions, new RequestDelegate(this) { // from class: w37
                public final /* synthetic */ i57 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b4 = 0;
                            final i57 i57Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            cn.g3(new Runnable() { // from class: l47
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    i57 i57Var2 = i57Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = i57Var2.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                i57.X1(sharedPreferences2, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                i57Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = i57Var2.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                i57.X1(sharedPreferences2, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                i57Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final i57 i57Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            cn.g3(new Runnable() { // from class: l47
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    i57 i57Var22 = i57Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = i57Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = i57Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            TLMethod_messages_getTopReactions tLMethod_messages_getTopReactions = new TLMethod_messages_getTopReactions();
            tLMethod_messages_getTopReactions.hash = l2.getLong("hash", 0L);
            tLMethod_messages_getTopReactions.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getTopReactions, new RequestDelegate(this) { // from class: w37
                public final /* synthetic */ i57 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 0;
                            final i57 i57Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            cn.g3(new Runnable() { // from class: l47
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    i57 i57Var22 = i57Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = i57Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = i57Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final i57 i57Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            cn.g3(new Runnable() { // from class: l47
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    i57 i57Var22 = i57Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = i57Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = i57Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                i57.X1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                i57Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
    }

    public final void Y1(jv6 jv6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new gi((Object) this, z, (Object) arrayList, (Object) jv6Var, (byte) 25));
    }

    public final ArrayList Z(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        int i;
        boolean z3;
        int i3;
        int i4;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i5 = -1;
        int i6 = -1;
        boolean z4 = false;
        int i7 = 0;
        while (true) {
            if (!z2) {
                break;
            }
            int indexOf = TextUtils.indexOf(charSequenceArr[0], !z4 ? "`" : "```", i7);
            if (indexOf == i5) {
                break;
            }
            if (i6 == i5) {
                z4 = charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`';
                i6 = indexOf;
                i7 = indexOf + (z4 ? 3 : 1);
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i8 = (z4 ? 3 : 1) + indexOf; i8 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i8) == '`'; i8++) {
                    indexOf++;
                }
                int i9 = (z4 ? 3 : 1) + indexOf;
                if (z4) {
                    char charAt = i6 > 0 ? charSequenceArr[0].charAt(i6 - 1) : (char) 0;
                    int i10 = (charAt == ' ' || charAt == '\n') ? 1 : 0;
                    int i11 = i6 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i11);
                    String str = "";
                    String substring = (indexOf2 < 0 || indexOf2 - i11 <= 0) ? "" : charSequenceArr[0].toString().substring(i11, indexOf2);
                    CharSequence h22 = h2(0, i6 - i10, charSequenceArr[0]);
                    int length = substring.length() + i11 + (!substring.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence h23 = h2(length, indexOf, charSequenceArr[0]);
                        int i12 = indexOf + 3;
                        char charAt2 = i12 < charSequenceArr[0].length() ? charSequenceArr[0].charAt(i12) : (char) 0;
                        CharSequence charSequence = charSequenceArr[0];
                        CharSequence h24 = h2(i12 + ((charAt2 == ' ' || charAt2 == '\n') ? 1 : 0), charSequence.length(), charSequence);
                        if (h22.length() != 0) {
                            h22 = cn.C(h22, "\n");
                        } else {
                            i10 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = cn.C("\n", h24);
                        }
                        if (h23.length() <= 0 || h23.charAt(h23.length() - 1) != '\n') {
                            i4 = 0;
                        } else {
                            h23 = h2(0, h23.length() - 1, h23);
                            i4 = 1;
                        }
                        if (!TextUtils.isEmpty(h23)) {
                            if (h23.length() > 1 && h23.charAt(0) == '\n') {
                                h23 = h23.subSequence(1, h23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = cn.C(h22, h23, h24);
                            TLRPC.TL_messageEntityPre tL_messageEntityPre = new TLRPC.TL_messageEntityPre();
                            int i13 = i10 ^ 1;
                            tL_messageEntityPre.offset = i6 + i13;
                            tL_messageEntityPre.length = ((((indexOf - i6) - 3) - (substring.length() + (!substring.isEmpty()))) + i13) - i4;
                            if (!TextUtils.isEmpty(substring) && substring.trim().length() != 0) {
                                str = substring;
                            }
                            tL_messageEntityPre.language = str;
                            arrayList.add(tL_messageEntityPre);
                            i9 -= 6;
                        }
                        i7 = i9;
                        z4 = false;
                        i5 = -1;
                        i6 = -1;
                    }
                    i7 = i9;
                    i5 = -1;
                } else {
                    int i14 = i6 + 1;
                    if (i14 != indexOf) {
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (!(charSequence2 instanceof Spanned) || ((xo2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), xo2.class)).length <= 0) {
                            CharSequence h25 = h2(0, i6, charSequenceArr[0]);
                            CharSequence h26 = h2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = cn.C(h25, h26, h2(indexOf + 1, charSequence3.length(), charSequence3));
                            TLRPC.TL_messageEntityCode tL_messageEntityCode = new TLRPC.TL_messageEntityCode();
                            tL_messageEntityCode.offset = i6;
                            tL_messageEntityCode.length = (indexOf - i6) - 1;
                            arrayList.add(tL_messageEntityCode);
                            i9 -= 2;
                        } else {
                            i7 = i9;
                            i5 = -1;
                        }
                    }
                    i7 = i9;
                    z4 = false;
                    i5 = -1;
                    i6 = -1;
                }
            }
        }
        if (i6 != i5 && z4) {
            CharSequence h27 = h2(0, i6, charSequenceArr[0]);
            CharSequence charSequence4 = charSequenceArr[0];
            charSequenceArr[0] = cn.C(h27, h2(i6 + 2, charSequence4.length(), charSequence4));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            TLRPC.TL_messageEntityCode tL_messageEntityCode2 = new TLRPC.TL_messageEntityCode();
            tL_messageEntityCode2.offset = i6;
            tL_messageEntityCode2.length = 1;
            arrayList.add(tL_messageEntityCode2);
        }
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence5;
            w5c[] w5cVarArr = (w5c[]) spanned.getSpans(0, charSequence5.length(), w5c.class);
            if (w5cVarArr != null && w5cVarArr.length > 0) {
                for (w5c w5cVar : w5cVarArr) {
                    int spanStart = spanned.getSpanStart(w5cVar);
                    int spanEnd = spanned.getSpanEnd(w5cVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (0; i3 < size; i3 + 1) {
                                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i3);
                                int i15 = messageEntity.offset;
                                i3 = (i15 <= spanStart || i15 + messageEntity.length > spanEnd) ? i3 + 1 : 0;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(w5cVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            fsc[] fscVarArr = (fsc[]) spanned.getSpans(0, charSequenceArr[0].length(), fsc.class);
            if (fscVarArr != null && fscVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < fscVarArr.length; i16++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    cq7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.u1(messagesController.b2(Utilities.A(fscVarArr[i16].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(fscVarArr[i16]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(fscVarArr[i16]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            esc[] escVarArr = (esc[]) spanned.getSpans(0, charSequenceArr[0].length(), esc.class);
            if (escVarArr != null && escVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < escVarArr.length; i17++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(escVarArr[i17]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(escVarArr[i17]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = escVarArr[i17].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    v5c v5cVar = escVarArr[i17].a;
                    if (v5cVar != null) {
                        int i18 = v5cVar.a;
                        int i19 = tL_messageEntityTextUrl.offset;
                        e(i18, i19, tL_messageEntityTextUrl.length + i19, arrayList);
                    }
                }
            }
            co[] coVarArr = (co[]) spanned.getSpans(0, charSequenceArr[0].length(), co.class);
            if (coVarArr != null && coVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (co coVar : coVarArr) {
                    if (coVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(coVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(coVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = coVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = coVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                }
            }
            xo2[] xo2VarArr = (xo2[]) spanned.getSpans(0, charSequenceArr[0].length(), xo2.class);
            if (xo2VarArr != null && xo2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (xo2 xo2Var : xo2VarArr) {
                    if (xo2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(xo2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(xo2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = xo2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                        }
                    }
                }
            }
            li9[] li9VarArr = (li9[]) spanned.getSpans(0, charSequenceArr[0].length(), li9.class);
            if (li9VarArr != null && li9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (li9 li9Var : li9VarArr) {
                    if (li9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(li9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(li9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = li9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            rk4.g(e4, true);
                        }
                    }
                }
            }
            jx4[] jx4VarArr = (jx4[]) spanned.getSpans(0, charSequenceArr[0].length(), jx4.class);
            if (jx4VarArr != null && jx4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (jx4 jx4Var : jx4VarArr) {
                    if (jx4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(jx4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(jx4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = jx4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            rk4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                cn.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i20 = 0; i20 < uRLSpanArr.length; i20++) {
                        URLSpan uRLSpan = uRLSpanArr[i20];
                        if (!(uRLSpan instanceof esc) && !(uRLSpan instanceof fsc) && !(uRLSpan instanceof jx4)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = spanned.getSpanStart(uRLSpanArr[i20]);
                            tL_messageEntityUrl.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i20]), charSequenceArr[0].length()) - tL_messageEntityUrl.offset;
                            tL_messageEntityUrl.url = uRLSpanArr[i20].getURL();
                            arrayList.add(tL_messageEntityUrl);
                            spannable.removeSpan(uRLSpanArr[i20]);
                        }
                    }
                }
            }
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (charSequence6 != null && charSequence6.length() >= 48) {
            Matcher matcher = k2.matcher(charSequence6);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                while (true) {
                    if (i < arrayList.size()) {
                        TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i);
                        int i21 = messageEntity2.offset;
                        i = (cn.D1(start, end, i21, messageEntity2.length + i21) && ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) || (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            rk4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            TLRPC.TL_messageEntityTonAddress tL_messageEntityTonAddress = new TLRPC.TL_messageEntityTonAddress();
                            tL_messageEntityTonAddress.offset = start;
                            tL_messageEntityTonAddress.length = end - start;
                            arrayList.add(tL_messageEntityTonAddress);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence6 = m1(m1(m1(charSequence6, X1, arrayList, new to6((byte) 13)), Y1, arrayList, new to6((byte) 14)), Z1, arrayList, new to6((byte) 15));
            if (z) {
                charSequence6 = m1(charSequence6, a2, arrayList, new to6((byte) 16));
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(0) == '\n' || charSequence6.charAt(0) == ' ')) {
            int i22 = 1;
            charSequence6 = charSequence6.subSequence(1, charSequence6.length());
            int i23 = 0;
            while (i23 < arrayList.size()) {
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(i23);
                int i24 = messageEntity3.offset;
                if (i24 == 0) {
                    messageEntity3.length -= i22;
                }
                messageEntity3.offset = Math.max(0, i24 - 1);
                i23++;
                i22 = 1;
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(charSequence6.length() - 1) == '\n' || charSequence6.charAt(charSequence6.length() - 1) == ' ')) {
            charSequence6 = charSequence6.subSequence(0, charSequence6.length() - 1);
            for (int i25 = 0; i25 < arrayList.size(); i25++) {
                TLRPC.MessageEntity messageEntity4 = (TLRPC.MessageEntity) arrayList.get(i25);
                if (messageEntity4.offset + messageEntity4.length > charSequence6.length()) {
                    messageEntity4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence6;
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x001e, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x001c, code lost:
    
        if (r7.l0[r11] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r7.o0 != false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [org.telegram.tlgen.TLMethod_messages_getFavedStickers] */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.telegram.tlgen.TLMethod_messages_getStickers] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.tlgen.TLMethod_messages_getStickers] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, boolean z2, boolean z3, int i) {
        ?? tLMethod_messages_getStickers;
        TLMethod_messages_getRecentStickers tLMethod_messages_getRecentStickers;
        boolean[] zArr = this.k0;
        boolean z4 = false;
        byte b = 1;
        if (z) {
            if (this.n0) {
                return;
            } else {
                this.n0 = true;
            }
        } else if (zArr[i]) {
            return;
        } else {
            zArr[i] = true;
        }
        if (z2) {
            getMessagesStorage().a.b(new s47(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = cq7.w1(this.currentAccount).e4;
        if (!z3) {
            if (Math.abs(System.currentTimeMillis() - (z ? sharedPreferences.getLong("lastGifLoadTime", 0L) : i == 0 ? sharedPreferences.getLong("lastStickersLoadTime", 0L) : i == 1 ? sharedPreferences.getLong("lastStickersLoadTimeMask", 0L) : i == 3 ? sharedPreferences.getLong("lastStickersLoadTimeGreet", 0L) : i == 5 ? sharedPreferences.getLong("lastStickersLoadTimeEmojiPacks", 0L) : i == 7 ? sharedPreferences.getLong("lastStickersLoadTimePremiumStickers", 0L) : sharedPreferences.getLong("lastStickersLoadTimeFavs", 0L))) < 3600000) {
                if (z) {
                    this.n0 = false;
                    return;
                } else {
                    zArr[i] = false;
                    return;
                }
            }
        }
        if (z) {
            TLMethod_messages_getSavedGifs tLMethod_messages_getSavedGifs = new TLMethod_messages_getSavedGifs();
            tLMethod_messages_getSavedGifs.hash = q(v28.d3, this.m0);
            getConnectionsManager().sendRequest(tLMethod_messages_getSavedGifs, new f47(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? tLMethod_messages_getFavedStickers = new TLMethod_messages_getFavedStickers();
            tLMethod_messages_getFavedStickers.hash = q(v28.d3, arrayListArr[i]);
            tLMethod_messages_getRecentStickers = tLMethod_messages_getFavedStickers;
        } else {
            if (i == 3) {
                tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                tLMethod_messages_getStickers.emoticon = "👋".concat(s24.c("⭐"));
                tLMethod_messages_getStickers.hash = q(v28.d3, arrayListArr[i]);
            } else if (i == 7) {
                tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                tLMethod_messages_getStickers.emoticon = "📂".concat(s24.c("⭐"));
                tLMethod_messages_getStickers.hash = q(v28.d3, arrayListArr[i]);
            } else {
                TLMethod_messages_getRecentStickers tLMethod_messages_getRecentStickers2 = new TLMethod_messages_getRecentStickers();
                tLMethod_messages_getRecentStickers2.hash = q(v28.d3, arrayListArr[i]);
                tLMethod_messages_getRecentStickers2.attached = i == 1;
                tLMethod_messages_getRecentStickers = tLMethod_messages_getRecentStickers2;
            }
            tLMethod_messages_getRecentStickers = tLMethod_messages_getStickers;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentStickers, new f47(this, i, b3));
    }

    public final void Z1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
            return;
        }
        byte b = 4;
        getMessagesStorage().a.b(new e27(this, tL_messages_stickerSet, b));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new i27(this, b));
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayListArr[0].get(i)).set;
            if (!stickerSet.archived) {
                j = s(j, stickerSet.id);
            }
            i++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v15 long, still in use, count: 2, list:
          (r13v15 long) from 0x01e5: PHI (r13v16 long) = (r13v15 long), (r13v18 long), (r13v19 long) binds: [B:196:0x01e1, B:162:0x01e3, B:161:0x01d8] A[DONT_GENERATE, DONT_INLINE]
          (r13v15 long) from 0x01df: CMP_L (r13v15 long), (0 long) A[WRAPPED] (LINE:480)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0382 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, gcc r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i57.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, gcc):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        long j = tL_messages_stickerSet.set.id;
        jv6 jv6Var = this.M;
        if (jv6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            int i = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, tL_messages_stickerSet);
            jv6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
            jv6 jv6Var2 = new jv6();
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                jv6Var2.k(document.id, document);
            }
            for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size(); i4++) {
                TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i4);
                String replace = tL_stickerPack.emoticon.replace("️", "");
                tL_stickerPack.emoticon = replace;
                ArrayList arrayList = (ArrayList) this.h0.get(replace);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.h0.put(tL_stickerPack.emoticon, arrayList);
                }
                for (int i5 = 0; i5 < tL_stickerPack.documents.size(); i5++) {
                    Long l = tL_stickerPack.documents.get(i5);
                    if (this.g0.h(l.longValue()) < 0) {
                        this.g0.k(l.longValue(), tL_stickerPack.emoticon);
                    }
                    TLRPC.Document document2 = (TLRPC.Document) jv6Var2.f(l.longValue());
                    if (document2 != null) {
                        arrayList.add(document2);
                    }
                }
            }
            this.b0[i] = t(arrayListArr[i]);
            getNotificationCenter().k(v28.z0, Integer.valueOf(i), Boolean.TRUE);
            d1(i, false, true);
        }
    }

    public final TLRPC.TL_messages_stickerSet b0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.Q.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    P0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            P0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1() {
        Throwable th;
        TLRPC.TL_emojiList tL_emojiList;
        SharedPreferences l = bs1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = l.getString("restrictedstatuses", null);
        long j = l.getLong("restrictedstatuses_last_check", 0L);
        byte b = 1;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    this.S1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    rk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TLMethod_account_getChannelRestrictedStatusEmojis tLMethod_account_getChannelRestrictedStatusEmojis = new TLMethod_account_getChannelRestrictedStatusEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    getConnectionsManager().sendRequest(tLMethod_account_getChannelRestrictedStatusEmojis, new h27(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                tL_emojiList = null;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 != null || System.currentTimeMillis() - j > 86400000) {
            TLMethod_account_getChannelRestrictedStatusEmojis tLMethod_account_getChannelRestrictedStatusEmojis2 = new TLMethod_account_getChannelRestrictedStatusEmojis();
            if (tL_emojiList2 != null) {
                tLMethod_account_getChannelRestrictedStatusEmojis2.hash = tL_emojiList2.hash;
            }
            getConnectionsManager().sendRequest(tLMethod_account_getChannelRestrictedStatusEmojis2, new h27(this, l, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final TLRPC.User user, final TLRPC.Chat chat, final boolean z2, final pl9 pl9Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        pl9 pl9Var2;
        SparseArray[] sparseArrayArr;
        int i6;
        boolean z4;
        final String str3;
        final int i7;
        final int i8;
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        int i1;
        long j8;
        boolean z5 = !z;
        if (this.P0 != 0) {
            this.j1 = false;
            getConnectionsManager().cancelRequest(this.P0, true);
            this.P0 = 0;
        }
        if (this.Q0 != 0) {
            getConnectionsManager().cancelRequest(this.Q0, true);
            this.Q0 = 0;
        }
        int[] iArr = this.a1;
        SparseArray[] sparseArrayArr2 = this.f1;
        boolean[] zArr = this.b1;
        ArrayList arrayList = this.c1;
        if (str != null) {
            j5 = 0;
            if (!z) {
                zArr[1] = false;
                zArr[0] = false;
                iArr[1] = 0;
                iArr[0] = 0;
                arrayList.clear();
                this.e1.clear();
                sparseArrayArr2[0].clear();
                sparseArrayArr2[1].clear();
                getNotificationCenter().k(v28.L0, Integer.valueOf(i));
            }
            str2 = str;
            j6 = j;
            i4 = 0;
        } else {
            if (arrayList.isEmpty()) {
                this.j1 = false;
                return;
            }
            j5 = 0;
            int i9 = v28.J0;
            if (i3 != 1) {
                if (i3 != 2) {
                    this.j1 = false;
                    return;
                }
                int i10 = this.i1 - 1;
                this.i1 = i10;
                if (i10 < 0) {
                    this.i1 = 0;
                    return;
                }
                if (i10 >= arrayList.size()) {
                    this.i1 = arrayList.size() - 1;
                }
                qh7 qh7Var = (qh7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(qh7Var.i1()), Integer.valueOf(f0()), Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                qh7 qh7Var2 = (qh7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(qh7Var2.i1()), Integer.valueOf(f0()), Long.valueOf(qh7.E0(qh7Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str4 = this.h1;
            qh7 qh7Var3 = (qh7) y50.g(1, arrayList);
            if (qh7.E0(qh7Var3.k) != j || zArr[0]) {
                i1 = qh7.E0(qh7Var3.k) == j3 ? qh7Var3.i1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                i1 = qh7Var3.i1();
                j8 = j;
            }
            j6 = j8;
            i4 = i1;
            str2 = str4;
            z5 = false;
        }
        if (str2 != null) {
            i5 = 1;
            if (str2.trim().startsWith("#") || str2.trim().startsWith("$")) {
                z3 = true;
                if (zArr[0] && !zArr[i5] && j3 != j5) {
                    j6 = j3;
                }
                if (j6 == j || !z5) {
                    j7 = j;
                    user2 = user;
                    chat2 = chat;
                    pl9Var2 = pl9Var;
                    sparseArrayArr = sparseArrayArr2;
                } else {
                    if (j3 != j5) {
                        TLRPC.InputPeer n1 = getMessagesController().n1(j3);
                        final TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                        tLMethod_messages_search.peer = n1;
                        this.R0 = j3;
                        int i12 = i5;
                        tLMethod_messages_search.limit = i12;
                        tLMethod_messages_search.q = str2;
                        if (user != null) {
                            tLMethod_messages_search.from_id = cq7.r1(user);
                            tLMethod_messages_search.flags |= i12;
                        } else if (chat != null) {
                            tLMethod_messages_search.from_id = cq7.p1(chat);
                            tLMethod_messages_search.flags |= i12;
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().F2(j6)) {
                                tLMethod_messages_search.saved_peer_id = getMessagesController().n1(j4);
                                tLMethod_messages_search.flags |= 4;
                            } else {
                                tLMethod_messages_search.top_msg_id = (int) j4;
                                tLMethod_messages_search.flags |= 2;
                            }
                        }
                        if (pl9Var != null) {
                            tLMethod_messages_search.saved_reaction.add(pl9Var.g());
                            tLMethod_messages_search.flags |= 8;
                        }
                        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                        this.Q0 = getConnectionsManager().sendRequest(tLMethod_messages_search, new RequestDelegate() { // from class: n47
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                final i57 i57Var = i57.this;
                                final long j9 = j3;
                                final TLMethod_messages_search tLMethod_messages_search2 = tLMethod_messages_search;
                                final long j10 = j;
                                final int i13 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final TLRPC.User user3 = user;
                                final TLRPC.Chat chat3 = chat;
                                final boolean z6 = z2;
                                final pl9 pl9Var3 = pl9Var;
                                cn.g3(new Runnable() { // from class: b57
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        i57 i57Var2 = i57.this;
                                        int[] iArr2 = i57Var2.a1;
                                        boolean[] zArr2 = i57Var2.b1;
                                        long j12 = i57Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            i57Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            TLMethod_messages_search tLMethod_messages_search3 = tLMethod_messages_search2;
                                            long j14 = j10;
                                            int i14 = i13;
                                            byte b3 = b;
                                            long j15 = j11;
                                            TLRPC.User user4 = user3;
                                            TLRPC.Chat chat4 = chat3;
                                            boolean z7 = z6;
                                            pl9 pl9Var4 = pl9Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                i57Var2.b2(tLMethod_messages_search3.q, j14, j13, i14, b3, j15, true, user4, chat4, z7, pl9Var4);
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                zArr2[1] = messages_messages.messages.isEmpty();
                                                iArr2[1] = messages_messages instanceof TLRPC.TL_messages_messagesSlice ? messages_messages.count : messages_messages.messages.size();
                                                i57Var2.b2(tLMethod_messages_search3.q, j14, j13, i14, b3, j15, true, user4, chat4, z7, pl9Var4);
                                            }
                                        }
                                    }
                                });
                            }
                        }, 2);
                        return;
                    }
                    j7 = j;
                    user2 = user;
                    chat2 = chat;
                    pl9Var2 = pl9Var;
                    sparseArrayArr = sparseArrayArr2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final TLMethod_messages_search tLMethod_messages_search2 = new TLMethod_messages_search();
                tLMethod_messages_search2.peer = getMessagesController().n1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = user2;
                this.Y0 = chat2;
                this.S0 = j4;
                this.U0 = pl9Var2;
                tLMethod_messages_search2.limit = 21;
                tLMethod_messages_search2.q = str2 == null ? str2 : "";
                tLMethod_messages_search2.offset_id = i4;
                if (user2 == null) {
                    tLMethod_messages_search2.from_id = cq7.r1(user2);
                    tLMethod_messages_search2.flags |= 1;
                } else if (chat2 != null) {
                    tLMethod_messages_search2.from_id = cq7.p1(chat2);
                    tLMethod_messages_search2.flags |= 1;
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || pl9Var2 == null || !z5) {
                    str3 = str2;
                    i7 = i6;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    cq7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    jv6 jv6Var = messagesController.Y4;
                    if (jv6Var != null && (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) jv6Var.f(j9)) != null) {
                        for (int i13 = 0; i13 < tL_messages_savedReactionsTags.tags.size(); i13++) {
                            if (pl9Var2.f(tL_messages_savedReactionsTags.tags.get(i13).reaction)) {
                                i8 = tL_messages_savedReactionsTags.tags.get(i13).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(tLMethod_messages_search2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    qs7 messagesStorage = getMessagesStorage();
                    TLRPC.Reaction g = pl9Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    zwc zwcVar = new zwc() { // from class: o47
                        @Override // zwc
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            i57 i57Var = i57.this;
                            if (i7 == i57Var.V0) {
                                i57Var.l1 = arrayList3.size() == i8;
                                i57Var.k1 = false;
                                i57Var.getMessagesController().p4(arrayList4, true);
                                i57Var.getMessagesController().i4(arrayList5, true);
                                rn.g(i57Var.currentAccount).d(arrayList6);
                                i57Var.e1 = arrayList3;
                                i57Var.o2();
                                i57Var.getNotificationCenter().k(v28.J0, Integer.valueOf(i), 0, Integer.valueOf(i57Var.f0()), Long.valueOf(j), Integer.valueOf(i57Var.i1), Integer.valueOf(i57Var.l0()), Boolean.TRUE);
                            }
                        }
                    };
                    nv3 nv3Var = messagesStorage.a;
                    String str5 = str2;
                    cs7 cs7Var = new cs7(messagesStorage, str5, j10, g, v28.W4, size, true, zwcVar);
                    str3 = str5;
                    nv3Var.b(cs7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().F2(j6)) {
                        tLMethod_messages_search2.saved_peer_id = getMessagesController().n1(this.S0);
                        tLMethod_messages_search2.flags |= 4;
                    } else {
                        tLMethod_messages_search2.top_msg_id = (int) this.S0;
                        tLMethod_messages_search2.flags |= 2;
                    }
                }
                if (pl9Var != null) {
                    tLMethod_messages_search2.saved_reaction.add(pl9Var.g());
                    tLMethod_messages_search2.flags |= 8;
                }
                tLMethod_messages_search2.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                this.h1 = str3;
                final int i14 = i7;
                final TLRPC.User user3 = user2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(tLMethod_messages_search2, new RequestDelegate() { // from class: p47
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                        final ArrayList arrayList3 = new ArrayList();
                        final i57 i57Var = i57.this;
                        final TLMethod_messages_search tLMethod_messages_search3 = tLMethod_messages_search2;
                        boolean z8 = z6;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int min = Math.min(messages_messages.messages.size(), tLMethod_messages_search3.limit - 1);
                            int i15 = 0;
                            while (i15 < min) {
                                boolean z9 = z8;
                                qh7 qh7Var4 = new qh7(i57Var.currentAccount, messages_messages.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (qh7Var4.J2()) {
                                    qh7Var4.V2 = true;
                                }
                                qh7Var4.Y5(str3, !z7);
                                arrayList3.add(qh7Var4);
                                i15++;
                                z8 = z9;
                            }
                        }
                        final boolean z10 = z8;
                        final int i16 = i14;
                        final boolean z11 = z2;
                        final long j12 = j11;
                        final long j13 = j;
                        final int i17 = i;
                        final long j14 = j3;
                        final long j15 = j4;
                        final TLRPC.User user4 = user3;
                        final TLRPC.Chat chat3 = chat;
                        cn.g3(new Runnable() { // from class: a57
                            @Override // java.lang.Runnable
                            public final void run() {
                                final i57 i57Var2 = i57.this;
                                if (i16 == i57Var2.V0) {
                                    i57Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        i57Var2.j1 = false;
                                    }
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 != null) {
                                        final TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                        int i18 = 0;
                                        while (i18 < messages_messages2.messages.size()) {
                                            TLRPC.Message message = messages_messages2.messages.get(i18);
                                            if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                messages_messages2.messages.remove(i18);
                                                i18--;
                                            }
                                            i18++;
                                        }
                                        i57Var2.getMessagesStorage().q1(messages_messages2.users, messages_messages2.chats, true, true);
                                        i57Var2.getMessagesController().p4(messages_messages2.users, false);
                                        i57Var2.getMessagesController().i4(messages_messages2.chats, false);
                                        final TLMethod_messages_search tLMethod_messages_search4 = tLMethod_messages_search3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i19 = i17;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final TLRPC.User user5 = user4;
                                        final TLRPC.Chat chat4 = chat3;
                                        Runnable runnable = new Runnable() { // from class: p37
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                i57 i57Var3 = i57.this;
                                                boolean[] zArr2 = i57Var3.b1;
                                                int[] iArr2 = i57Var3.a1;
                                                ArrayList arrayList5 = i57Var3.c1;
                                                SparseArray[] sparseArrayArr3 = i57Var3.f1;
                                                ArrayList arrayList6 = i57Var3.d1;
                                                TLMethod_messages_search tLMethod_messages_search5 = tLMethod_messages_search4;
                                                int i20 = tLMethod_messages_search5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i21 = i19;
                                                boolean z15 = true;
                                                if (i20 == 0 && j21 == j22) {
                                                    i57Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr3[0].clear();
                                                    sparseArrayArr3[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    i57Var3.getNotificationCenter().k(v28.L0, Integer.valueOf(i21));
                                                } else {
                                                    j20 = j22;
                                                }
                                                TLRPC.messages_Messages messages_messages3 = messages_messages2;
                                                int min2 = Math.min(messages_messages3.messages.size(), tLMethod_messages_search5.limit - 1);
                                                int i22 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i22 >= min2) {
                                                        break;
                                                    }
                                                    qh7 qh7Var5 = (qh7) arrayList4.get(i22);
                                                    arrayList6.add(qh7Var5);
                                                    int i23 = min2;
                                                    sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(qh7Var5.i1(), qh7Var5);
                                                    i22++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i23;
                                                    sparseArrayArr3 = sparseArrayArr3;
                                                }
                                                i57Var3.o2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = messages_messages3.messages.size() < tLMethod_messages_search5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((messages_messages3 instanceof TLRPC.TL_messages_messagesSlice) || (messages_messages3 instanceof TLRPC.TL_messages_channelMessages)) ? messages_messages3.count : messages_messages3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i24 = v28.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    v28 notificationCenter = i57Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i21);
                                                    Integer valueOf2 = Integer.valueOf(i57Var3.f0());
                                                    Boolean valueOf3 = Boolean.valueOf(z17);
                                                    Object[] objArr = new Object[7];
                                                    objArr[0] = valueOf;
                                                    objArr[z14 ? 1 : 0] = 0;
                                                    objArr[2] = valueOf2;
                                                    objArr[3] = 0L;
                                                    objArr[4] = 0;
                                                    objArr[5] = 0;
                                                    objArr[6] = valueOf3;
                                                    notificationCenter.k(i24, objArr);
                                                } else if (z16) {
                                                    if (i57Var3.i1 >= arrayList5.size()) {
                                                        i57Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    qh7 qh7Var6 = (qh7) arrayList5.get(i57Var3.i1);
                                                    v28 notificationCenter2 = i57Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i21);
                                                    Integer valueOf5 = Integer.valueOf(qh7Var6.i1());
                                                    Integer valueOf6 = Integer.valueOf(i57Var3.f0());
                                                    Long valueOf7 = Long.valueOf(qh7.E0(qh7Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(i57Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(i57Var3.l0());
                                                    Boolean valueOf10 = Boolean.valueOf(z17);
                                                    Object[] objArr2 = new Object[7];
                                                    objArr2[0] = valueOf4;
                                                    objArr2[z14 ? 1 : 0] = valueOf5;
                                                    objArr2[2] = valueOf6;
                                                    objArr2[3] = valueOf7;
                                                    objArr2[4] = valueOf8;
                                                    objArr2[5] = valueOf9;
                                                    objArr2[6] = valueOf10;
                                                    notificationCenter2.k(i24, objArr2);
                                                } else if (z13) {
                                                    v28 notificationCenter3 = i57Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i21);
                                                    Integer valueOf12 = Integer.valueOf(i57Var3.f0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(i57Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(i57Var3.l0());
                                                    Object[] objArr3 = new Object[7];
                                                    objArr3[0] = valueOf11;
                                                    objArr3[z14 ? 1 : 0] = 0;
                                                    objArr3[2] = valueOf12;
                                                    objArr3[3] = valueOf13;
                                                    objArr3[4] = valueOf14;
                                                    objArr3[5] = valueOf15;
                                                    objArr3[6] = Boolean.FALSE;
                                                    notificationCenter3.k(i24, objArr3);
                                                }
                                                if (j21 == j20 && zArr2[0]) {
                                                    long j23 = j18;
                                                    if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                        return;
                                                    }
                                                    i57Var3.b2(i57Var3.h1, j20, j23, i21, 0, j19, true, user5, chat4, z17, i57Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            i57Var2.a1(arrayList4, j17, 0, i57Var2.S0, runnable, i19, null);
                                        } else {
                                            runnable.run();
                                        }
                                    }
                                }
                            }
                        });
                    }
                }, 2);
            }
        } else {
            i5 = 1;
        }
        z3 = false;
        if (zArr[0]) {
            j6 = j3;
        }
        if (j6 == j) {
        }
        j7 = j;
        user2 = user;
        chat2 = chat;
        pl9Var2 = pl9Var;
        sparseArrayArr = sparseArrayArr2;
        final TLMethod_messages_search tLMethod_messages_search22 = new TLMethod_messages_search();
        tLMethod_messages_search22.peer = getMessagesController().n1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = user2;
        this.Y0 = chat2;
        this.S0 = j4;
        this.U0 = pl9Var2;
        tLMethod_messages_search22.limit = 21;
        tLMethod_messages_search22.q = str2 == null ? str2 : "";
        tLMethod_messages_search22.offset_id = i4;
        if (user2 == null) {
        }
        this.k1 = false;
        this.l1 = false;
        i6 = this.V0 + 1;
        this.V0 = i6;
        if (j7 != getUserConfig().e()) {
        }
        if (z4) {
        }
        str3 = str2;
        i7 = i6;
        if (this.S0 != 0) {
        }
        if (pl9Var != null) {
        }
        tLMethod_messages_search22.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        this.h1 = str3;
        final int i142 = i7;
        final TLRPC.User user32 = user2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(tLMethod_messages_search22, new RequestDelegate() { // from class: p47
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ArrayList arrayList3 = new ArrayList();
                final i57 i57Var = i57.this;
                final TLMethod_messages_search tLMethod_messages_search3 = tLMethod_messages_search22;
                boolean z8 = z62;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int min = Math.min(messages_messages.messages.size(), tLMethod_messages_search3.limit - 1);
                    int i15 = 0;
                    while (i15 < min) {
                        boolean z9 = z8;
                        qh7 qh7Var4 = new qh7(i57Var.currentAccount, messages_messages.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (qh7Var4.J2()) {
                            qh7Var4.V2 = true;
                        }
                        qh7Var4.Y5(str3, !z72);
                        arrayList3.add(qh7Var4);
                        i15++;
                        z8 = z9;
                    }
                }
                final boolean z10 = z8;
                final int i16 = i142;
                final boolean z11 = z2;
                final long j12 = j112;
                final long j13 = j;
                final int i17 = i;
                final long j14 = j3;
                final long j15 = j4;
                final TLRPC.User user4 = user32;
                final TLRPC.Chat chat3 = chat;
                cn.g3(new Runnable() { // from class: a57
                    @Override // java.lang.Runnable
                    public final void run() {
                        final i57 i57Var2 = i57.this;
                        if (i16 == i57Var2.V0) {
                            i57Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                i57Var2.j1 = false;
                            }
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 != null) {
                                final TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                int i18 = 0;
                                while (i18 < messages_messages2.messages.size()) {
                                    TLRPC.Message message = messages_messages2.messages.get(i18);
                                    if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                        messages_messages2.messages.remove(i18);
                                        i18--;
                                    }
                                    i18++;
                                }
                                i57Var2.getMessagesStorage().q1(messages_messages2.users, messages_messages2.chats, true, true);
                                i57Var2.getMessagesController().p4(messages_messages2.users, false);
                                i57Var2.getMessagesController().i4(messages_messages2.chats, false);
                                final TLMethod_messages_search tLMethod_messages_search4 = tLMethod_messages_search3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i19 = i17;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final TLRPC.User user5 = user4;
                                final TLRPC.Chat chat4 = chat3;
                                Runnable runnable = new Runnable() { // from class: p37
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        i57 i57Var3 = i57.this;
                                        boolean[] zArr2 = i57Var3.b1;
                                        int[] iArr2 = i57Var3.a1;
                                        ArrayList arrayList5 = i57Var3.c1;
                                        SparseArray[] sparseArrayArr3 = i57Var3.f1;
                                        ArrayList arrayList6 = i57Var3.d1;
                                        TLMethod_messages_search tLMethod_messages_search5 = tLMethod_messages_search4;
                                        int i20 = tLMethod_messages_search5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i21 = i19;
                                        boolean z15 = true;
                                        if (i20 == 0 && j21 == j22) {
                                            i57Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr3[0].clear();
                                            sparseArrayArr3[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            i57Var3.getNotificationCenter().k(v28.L0, Integer.valueOf(i21));
                                        } else {
                                            j20 = j22;
                                        }
                                        TLRPC.messages_Messages messages_messages3 = messages_messages2;
                                        int min2 = Math.min(messages_messages3.messages.size(), tLMethod_messages_search5.limit - 1);
                                        int i22 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i22 >= min2) {
                                                break;
                                            }
                                            qh7 qh7Var5 = (qh7) arrayList4.get(i22);
                                            arrayList6.add(qh7Var5);
                                            int i23 = min2;
                                            sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(qh7Var5.i1(), qh7Var5);
                                            i22++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i23;
                                            sparseArrayArr3 = sparseArrayArr3;
                                        }
                                        i57Var3.o2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = messages_messages3.messages.size() < tLMethod_messages_search5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((messages_messages3 instanceof TLRPC.TL_messages_messagesSlice) || (messages_messages3 instanceof TLRPC.TL_messages_channelMessages)) ? messages_messages3.count : messages_messages3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i24 = v28.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            v28 notificationCenter = i57Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i21);
                                            Integer valueOf2 = Integer.valueOf(i57Var3.f0());
                                            Boolean valueOf3 = Boolean.valueOf(z17);
                                            Object[] objArr = new Object[7];
                                            objArr[0] = valueOf;
                                            objArr[z14 ? 1 : 0] = 0;
                                            objArr[2] = valueOf2;
                                            objArr[3] = 0L;
                                            objArr[4] = 0;
                                            objArr[5] = 0;
                                            objArr[6] = valueOf3;
                                            notificationCenter.k(i24, objArr);
                                        } else if (z16) {
                                            if (i57Var3.i1 >= arrayList5.size()) {
                                                i57Var3.i1 = arrayList5.size() - 1;
                                            }
                                            qh7 qh7Var6 = (qh7) arrayList5.get(i57Var3.i1);
                                            v28 notificationCenter2 = i57Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i21);
                                            Integer valueOf5 = Integer.valueOf(qh7Var6.i1());
                                            Integer valueOf6 = Integer.valueOf(i57Var3.f0());
                                            Long valueOf7 = Long.valueOf(qh7.E0(qh7Var6.k));
                                            Integer valueOf8 = Integer.valueOf(i57Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(i57Var3.l0());
                                            Boolean valueOf10 = Boolean.valueOf(z17);
                                            Object[] objArr2 = new Object[7];
                                            objArr2[0] = valueOf4;
                                            objArr2[z14 ? 1 : 0] = valueOf5;
                                            objArr2[2] = valueOf6;
                                            objArr2[3] = valueOf7;
                                            objArr2[4] = valueOf8;
                                            objArr2[5] = valueOf9;
                                            objArr2[6] = valueOf10;
                                            notificationCenter2.k(i24, objArr2);
                                        } else if (z13) {
                                            v28 notificationCenter3 = i57Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i21);
                                            Integer valueOf12 = Integer.valueOf(i57Var3.f0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(i57Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(i57Var3.l0());
                                            Object[] objArr3 = new Object[7];
                                            objArr3[0] = valueOf11;
                                            objArr3[z14 ? 1 : 0] = 0;
                                            objArr3[2] = valueOf12;
                                            objArr3[3] = valueOf13;
                                            objArr3[4] = valueOf14;
                                            objArr3[5] = valueOf15;
                                            objArr3[6] = Boolean.FALSE;
                                            notificationCenter3.k(i24, objArr3);
                                        }
                                        if (j21 == j20 && zArr2[0]) {
                                            long j23 = j18;
                                            if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                return;
                                            }
                                            i57Var3.b2(i57Var3.h1, j20, j23, i21, 0, j19, true, user5, chat4, z17, i57Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    i57Var2.a1(arrayList4, j17, 0, i57Var2.S0, runnable, i19, null);
                                } else {
                                    runnable.run();
                                }
                            }
                        }
                    }
                });
            }
        }, 2);
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 >= size) {
                arrayList.add(0, document);
                break;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i3);
            if (document2.id == document.id) {
                this.m0.remove(i3);
                this.m0.add(0, document2);
                break;
            }
            i3++;
        }
        if ((this.m0.size() > getMessagesController().r4.i1.f() && !yuc.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.j1.f()) {
            getMessagesStorage().a.b(new l27(this, (TLRPC.Document) pl4.n(1, this.m0), (byte) 1));
            if (z) {
                cn.g3(new r17(document, (byte) 3));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (this.N1) {
            return;
        }
        if (!this.O1 || z) {
            SharedPreferences l = bs1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(X0(l));
            this.N1 = true;
            this.O1 = true;
            TLMethod_messages_getDefaultTagReactions tLMethod_messages_getDefaultTagReactions = new TLMethod_messages_getDefaultTagReactions();
            tLMethod_messages_getDefaultTagReactions.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getDefaultTagReactions, new h27(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(boolean z, String str, cxc cxcVar) {
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets;
        if (z) {
            TLMethod_messages_searchEmojiStickerSets tLMethod_messages_searchEmojiStickerSets = new TLMethod_messages_searchEmojiStickerSets();
            tLMethod_messages_searchEmojiStickerSets.q = str;
            tLMethod_messages_searchStickerSets = tLMethod_messages_searchEmojiStickerSets;
        } else {
            TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets2 = new TLMethod_messages_searchStickerSets();
            tLMethod_messages_searchStickerSets2.q = str;
            tLMethod_messages_searchStickerSets = tLMethod_messages_searchStickerSets2;
        }
        getConnectionsManager().sendRequestTyped(tLMethod_messages_searchStickerSets, new oc((byte) 0), new f55(cxcVar, (byte) 1));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        if (i != 3) {
            if (qh7.F4(document) || qh7.U2(document, true)) {
                int i5 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i5 < arrayListArr[i].size()) {
                        TLRPC.Document document2 = (TLRPC.Document) arrayListArr[i].get(i5);
                        if (document2.id == document.id) {
                            arrayListArr[i].remove(i5);
                            if (!z) {
                                arrayListArr[i].add(0, document2);
                            }
                        } else {
                            i5++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                byte b = 6;
                int i6 = v28.Y4;
                if (i == 2) {
                    if (z) {
                        v28.e().k(i6, 0, document, 4);
                    } else {
                        v28.e().k(i6, 0, document, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    TLMethod_messages_faveSticker tLMethod_messages_faveSticker = new TLMethod_messages_faveSticker();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_messages_faveSticker.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_messages_faveSticker.unfave = z;
                    getConnectionsManager().sendRequest(tLMethod_messages_faveSticker, new vi5(this, obj, tLMethod_messages_faveSticker, (byte) 11));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        v28.e().k(i6, 0, document, 3);
                        TLMethod_messages_saveRecentSticker tLMethod_messages_saveRecentSticker = new TLMethod_messages_saveRecentSticker();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tLMethod_messages_saveRecentSticker.id = tL_inputDocument2;
                        tL_inputDocument2.id = document.id;
                        tL_inputDocument2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tL_inputDocument2.file_reference = bArr2;
                        if (bArr2 == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tLMethod_messages_saveRecentSticker.unsave = true;
                        getConnectionsManager().sendRequest(tLMethod_messages_saveRecentSticker, new vi5(this, obj, tLMethod_messages_saveRecentSticker, (byte) 12));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new hk4(this, i, z ? document : (TLRPC.Document) pl4.n(1, arrayListArr[i]), b));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(v28.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final g57 d2(boolean z, String str, String str2, cxc cxcVar, boolean z2) {
        g57 g57Var = new g57(str, str2, z);
        h57 h57Var = (h57) this.W1.get(g57Var);
        if (h57Var == null || (h57Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(g57Var)) {
                hashMap.put(g57Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new ov((Object) this, (Object) g57Var, (Object) h57Var, (Object) cxcVar, (byte) 15), false);
                return g57Var;
            }
        }
        if (h57Var != null) {
            cxcVar.a(h57Var.a);
            return g57Var;
        }
        cxcVar.a(new ArrayList());
        return g57Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, boolean z, boolean z2, boolean z3, cxc cxcVar) {
        long j;
        TLMethod_messages_getMaskStickers tLMethod_messages_getMaskStickers;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new kv1(this, i, z2, cxcVar);
                return;
            } else {
                if (cxcVar != null) {
                    cxcVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (cxcVar != null) {
                    cxcVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (cxcVar != null) {
                    cxcVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new tf5((Object) this, i, (Object) cxcVar, (byte) 8));
            return;
        }
        if (i == 3 || i == 6) {
            char c = i != 6 ? (char) 0 : (char) 1;
            TLRPC.TL_messages_allStickers tL_messages_allStickers = new TLRPC.TL_messages_allStickers();
            tL_messages_allStickers.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                tL_messages_allStickers.sets.add(((TLRPC.StickerSetCovered) arrayListArr[c].get(i3)).set);
            }
            u1(i, tL_messages_allStickers, new hq0(cxcVar, b));
            return;
        }
        if (i == 4) {
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetAnimatedEmoji();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new no7((Object) this, i, (Object) cxcVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            TLMethod_messages_getAllStickers tLMethod_messages_getAllStickers = new TLMethod_messages_getAllStickers();
            j = z2 ? 0L : jArr[i];
            tLMethod_messages_getAllStickers.hash = j;
            tLMethod_messages_getMaskStickers = tLMethod_messages_getAllStickers;
        } else if (i == 5) {
            TLMethod_messages_getEmojiStickers tLMethod_messages_getEmojiStickers = new TLMethod_messages_getEmojiStickers();
            j = z2 ? 0L : jArr[i];
            tLMethod_messages_getEmojiStickers.hash = j;
            tLMethod_messages_getMaskStickers = tLMethod_messages_getEmojiStickers;
        } else {
            TLMethod_messages_getMaskStickers tLMethod_messages_getMaskStickers2 = new TLMethod_messages_getMaskStickers();
            j = z2 ? 0L : jArr[i];
            tLMethod_messages_getMaskStickers2.hash = j;
            tLMethod_messages_getMaskStickers = tLMethod_messages_getMaskStickers2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getMaskStickers, new bi((Object) this, i, (Object) cxcVar, j, (byte) 3));
    }

    public final void e2(String str) {
        cq7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int f0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        return this.i1 > 0 ? i | 2 : i;
    }

    public final void f1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (hashSet.contains(str)) {
            return;
        }
        if (!z || this.U.get(str) == null) {
            hashSet.add(str);
            if (z2) {
                getMessagesStorage().a.b(new o27(this, str, z, (byte) 1));
                return;
            }
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            if (Objects.equals(getUserConfig().f0, str)) {
                tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
            } else if (z) {
                TLRPC.TL_inputStickerSetDice tL_inputStickerSetDice = new TLRPC.TL_inputStickerSetDice();
                tL_inputStickerSetDice.emoticon = str;
                tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetDice;
            } else {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = str;
                tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new am1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        d57 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || im3.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: q37
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    i57 i57Var;
                    int i6 = i3;
                    long j5 = j3;
                    i57 i57Var2 = i57.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = i57Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = i57Var2.getMessagesStorage().b;
                            Locale locale2 = Locale.US;
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        }
                        if (queryFinalized.next()) {
                            i4 = queryFinalized.intValue(0);
                            i5 = queryFinalized.intValue(1);
                        } else {
                            i4 = -1;
                            i5 = 0;
                        }
                        queryFinalized.dispose();
                        if (i4 == -1 && im3.B(j6)) {
                            SQLiteCursor queryFinalized2 = i57Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                i57Var2.M1(b, i7, j6, j4);
                                i57Var = i57Var2;
                            } else {
                                j4 = j5;
                                i57Var = i57Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            i57Var = i57Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        cn.g3(new c37(i57Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        rk4.g(e, z2);
                    }
                }
            });
            return;
        }
        TLMethod_messages_getSearchCounters tLMethod_messages_getSearchCounters = new TLMethod_messages_getSearchCounters();
        if (i == 0) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPhotoVideo());
        } else if (i == 1) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterDocument());
        } else if (i == 2) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterRoundVoice());
        } else if (i == 3) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterUrl());
        } else if (i == 4) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterMusic());
        } else if (i == 5) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterGif());
        } else if (i == 8) {
            tLMethod_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPoll());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                tLMethod_messages_getSearchCounters.saved_peer_id = getMessagesController().n1(j3);
                tLMethod_messages_getSearchCounters.flags |= 4;
            } else {
                tLMethod_messages_getSearchCounters.top_msg_id = (int) j3;
                tLMethod_messages_getSearchCounters.flags |= 1;
            }
        }
        tLMethod_messages_getSearchCounters.peer = getMessagesController().n1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getSearchCounters, new RequestDelegate() { // from class: k27
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    cn.g3(new c37(i57.this, j, false, ((TLRPC.TL_messages_searchCounter) vector.objects.get(0)).count, i, 0, j3, i3));
                }
            }
        }), i3);
    }

    public final void g1(boolean z, boolean z2) {
        ArrayList[] arrayListArr = this.y0;
        if (arrayListArr[z ? 1 : 0].isEmpty()) {
            return;
        }
        arrayListArr[z ? 1 : 0].clear();
        ArrayList[] arrayListArr2 = this.w0;
        long r = r(arrayListArr2[z ? 1 : 0], z);
        long[] jArr = this.t0;
        jArr[z ? 1 : 0] = r;
        byte b = 0;
        getNotificationCenter().k(z ? v28.C0 : v28.B0, new Object[0]);
        L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new TLMethod_messages_readFeaturedStickers(), new jj2(b));
        }
    }

    public final void g2(yg0 yg0Var, String str, String str2, String str3) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = str;
        e0(this.currentAccount).n0(tL_inputStickerSetShortName, 0, false, false, new se(str2, yg0Var, str3, (byte) 28));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new e60((li0) this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        byte b = 0;
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            TLMethod_messages_readFeaturedStickers tLMethod_messages_readFeaturedStickers = new TLMethod_messages_readFeaturedStickers();
            tLMethod_messages_readFeaturedStickers.id.add(Long.valueOf(j));
            getConnectionsManager().sendRequest(tLMethod_messages_readFeaturedStickers, new jj2(b));
            cn.h3(new g37(this, j, (byte) 1), 1000L);
        }
    }

    public final void i1(long j, boolean z) {
        this.P.remove(Long.valueOf(j));
        ArrayList arrayList = this.O;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void i2(long j, long j3, boolean z) {
        d57 V = V(j, j3);
        if (V == null || V.c == z) {
            return;
        }
        V.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
    }

    public final Integer j0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList;
        double d;
        int i;
        double d3;
        c59 c59Var;
        b59 b59Var;
        b59 b59Var2;
        double d4;
        int i3;
        c59 c59Var2;
        b59 b59Var3;
        if ((z && (!yk0.h().j() || yk0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
            return null;
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = arrayList2.get(i5);
            i5++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = tL_premiumSubscriptionOption;
            if (!z) {
                b59Var2 = null;
                if (tL_premiumSubscriptionOption2.months == 1) {
                    if (e41.b()) {
                    }
                    d4 = tL_premiumSubscriptionOption2.amount;
                    i3 = tL_premiumSubscriptionOption2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (tL_premiumSubscriptionOption2.current) {
                b59Var2 = null;
                if (Objects.equals(tL_premiumSubscriptionOption2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), yk0.h().e)) {
                    if (!e41.b() || (c59Var2 = yk0.l) == null) {
                        d4 = tL_premiumSubscriptionOption2.amount;
                        i3 = tL_premiumSubscriptionOption2.months;
                    } else {
                        ArrayList arrayList3 = c59Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                b59Var3 = b59Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            b59Var3 = (b59) obj;
                            String str = ((a59) ((ArrayList) b59Var3.b.b).get(0)).d;
                            int i7 = tL_premiumSubscriptionOption2.months;
                            if (i7 != 12) {
                                Locale locale = Locale.ROOT;
                                if (str.equals("P" + i7 + "M")) {
                                    break;
                                }
                            } else if (str.equals("P1Y")) {
                                break;
                            }
                        }
                        if (b59Var3 == null) {
                            d4 = tL_premiumSubscriptionOption2.amount;
                            i3 = tL_premiumSubscriptionOption2.months;
                        } else {
                            d4 = ((a59) ((ArrayList) b59Var3.b.b).get(0)).b;
                            i3 = tL_premiumSubscriptionOption2.months;
                        }
                    }
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = arrayList4.get(i9);
            i9++;
            TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption4 = tL_premiumSubscriptionOption3;
            if (z2 && tL_premiumSubscriptionOption4.months == 12) {
                if (e41.b() || (c59Var = yk0.l) == null) {
                    arrayList = arrayList4;
                    d = tL_premiumSubscriptionOption4.amount;
                    i = tL_premiumSubscriptionOption4.months;
                } else {
                    ArrayList arrayList5 = c59Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            b59Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        b59Var = (b59) obj2;
                        String str2 = ((a59) ((ArrayList) b59Var.b.b).get(i4)).d;
                        int i11 = tL_premiumSubscriptionOption4.months;
                        arrayList = arrayList4;
                        if (i11 != 12) {
                            Locale locale2 = Locale.ROOT;
                            if (str2.equals("P" + i11 + "M")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        } else {
                            if (str2.equals("P1Y")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        }
                    }
                    if (b59Var == null) {
                        d3 = tL_premiumSubscriptionOption4.amount / tL_premiumSubscriptionOption4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((a59) ((ArrayList) b59Var.b.b).get(0)).b;
                        i = tL_premiumSubscriptionOption4.months;
                    }
                }
                d3 = d / i;
                i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i8 <= 0) {
            return null;
        }
        return Integer.valueOf(i8);
    }

    public final void j1(long j, boolean z) {
        this.O.remove(Long.valueOf(j));
        ArrayList arrayList = this.P;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void j2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        k2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList k0(int i, boolean z) {
        ArrayList[] arrayListArr = this.j0;
        ArrayList arrayList = arrayListArr[i];
        if (i == 7) {
            return new ArrayList(arrayListArr[i]);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, Math.min(arrayList.size(), 20)));
        if (z && !arrayList2.isEmpty()) {
            arrayList2.add(0, new TLRPC.TL_documentEmpty());
        }
        return arrayList2;
    }

    public final void k1(long j, boolean z, boolean z2) {
        int i = z ? 5 : z2 ? 1 : 0;
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((TLRPC.TL_messages_stickerSet) u0.get(i3)).set.id == j) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i3);
                    u0.remove(i3);
                    u0.add(0, tL_messages_stickerSet);
                    getNotificationCenter().k(v28.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(final Context context, final TLObject tLObject, final TLRPC.Document document, final int i, final e eVar, final FrameLayout frameLayout, final boolean z, boolean z2, final Runnable runnable, boolean z3) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        int i3;
        int i4;
        ArrayList[] arrayListArr;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
        int i5;
        boolean z4 = tLObject instanceof TLRPC.TL_messages_stickerSet;
        jv6 jv6Var = this.M;
        if (z4) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet2.set;
        } else {
            if (!(tLObject instanceof TLRPC.StickerSetCovered)) {
                zz1.d(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
                return;
            }
            stickerSet = ((TLRPC.StickerSetCovered) tLObject).set;
            if (i == 2) {
                stickerSet2 = stickerSet;
                tL_messages_stickerSet = null;
                i3 = !stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                stickerSet2.archived = i != 1;
                i4 = 0;
                while (true) {
                    arrayListArr = this.K;
                    if (i4 < arrayListArr[i3].size()) {
                        tL_messages_stickerSet3 = tL_messages_stickerSet;
                        i5 = 0;
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayListArr[i3].get(i4);
                    tL_messages_stickerSet3 = tL_messages_stickerSet;
                    if (tL_messages_stickerSet4.set.id == stickerSet2.id) {
                        arrayListArr[i3].remove(i4);
                        if (i == 2) {
                            tL_messages_stickerSet4.set.title = stickerSet2.title;
                            arrayListArr[i3].add(0, tL_messages_stickerSet4);
                        } else if (z3) {
                            jv6Var.l(tL_messages_stickerSet4.set.id);
                            this.N.l(tL_messages_stickerSet4.set.id);
                            this.R.remove(tL_messages_stickerSet4.set.short_name);
                        }
                        i5 = i4;
                    } else {
                        i4++;
                        tL_messages_stickerSet = tL_messages_stickerSet3;
                    }
                }
                long t = t(arrayListArr[i3]);
                this.b0[i3] = t;
                int i6 = i3;
                O1(i6, this.c0[i3], t, arrayListArr[i3]);
                final int i7 = i6;
                jv6 jv6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) jv6Var2.f(stickerSet2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, false);
                } else {
                    dmb dmbVar = new dmb(context, tLObject, 1, i, document, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    j1(stickerSet2.id, true);
                    s51 s51Var = new s51(null, context, false);
                    final int i8 = i5;
                    final TLRPC.StickerSet stickerSet3 = stickerSet2;
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = tL_messages_stickerSet3;
                    s51Var.b = new Runnable() { // from class: s27
                        @Override // java.lang.Runnable
                        public final void run() {
                            i57 i57Var = i57.this;
                            long[] jArr = i57Var.b0;
                            ArrayList[] arrayListArr2 = i57Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            TLRPC.StickerSet stickerSet4 = stickerSet3;
                            i57Var.j1(stickerSet4.id, false);
                            stickerSet4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                            arrayList.add(i9, tL_messages_stickerSet6);
                            i57Var.M.k(stickerSet4.id, tL_messages_stickerSet6);
                            i57Var.N.k(stickerSet4.id, tL_messages_stickerSet6);
                            String str = stickerSet4.short_name;
                            if (str != null) {
                                i57Var.R.put(str.toLowerCase(), tL_messages_stickerSet6);
                            }
                            i57Var.X.l(stickerSet4.id);
                            long t2 = i57.t(arrayListArr2[b]);
                            jArr[b] = t2;
                            i57Var.O1(b, i57Var.c0[b], t2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            i57Var.getNotificationCenter().k(v28.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: t27
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            i57.this.l2(context, i, eVar, frameLayout, z, tLObject, stickerSet3, document, i7, false);
                        }
                    };
                    i7 = i7;
                    s51Var.c = runnable3;
                    dmbVar.setButton(s51Var);
                    jv6Var2.k(stickerSet3.id, new r17(s51Var, (byte) 1));
                    if (frameLayout != null) {
                        u51.f(frameLayout, dmbVar, 2750).j();
                    } else {
                        u51.g(eVar, dmbVar, 2750).j();
                    }
                }
                getNotificationCenter().k(v28.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) jv6Var.f(stickerSet.id);
            if (tL_messages_stickerSet2 == null) {
                return;
            }
        }
        tL_messages_stickerSet = tL_messages_stickerSet2;
        stickerSet2 = stickerSet;
        if (!stickerSet2.masks) {
        }
        stickerSet2.archived = i != 1;
        i4 = 0;
        while (true) {
            arrayListArr = this.K;
            if (i4 < arrayListArr[i3].size()) {
            }
            i4++;
            tL_messages_stickerSet = tL_messages_stickerSet3;
        }
        long t2 = t(arrayListArr[i3]);
        this.b0[i3] = t2;
        int i62 = i3;
        O1(i62, this.c0[i3], t2, arrayListArr[i3]);
        final int i72 = i62;
        jv6 jv6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(v28.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = bs1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v((String) entry.getValue()));
                    TL_aicompose.inputAiComposeStyle TLdeserialize = TL_aicompose.inputAiComposeStyle.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        this.u1.k(Utilities.A(entry.getKey()).longValue(), TLdeserialize);
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int l0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        return isEmpty ? Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size()) : Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void l1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        i3a i3aVar = this.D0;
        ArrayList arrayList = i3aVar.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((h3a) arrayList.get(i)).d && str.equals(((h3a) arrayList.get(i)).b)) {
                        arrayList.remove(i);
                        break;
                    }
                    i++;
                }
            }
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((h3a) arrayList.get(i3)).d && str.equals(((h3a) arrayList.get(i3)).b)) {
                        ((h3a) arrayList.get(i3)).d = false;
                        ((h3a) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                i3aVar.h();
            }
        }
        if (z2) {
            v28.f(i3aVar.c).k(v28.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        tL_inputStickerSetID.id = j;
        if (i == 0) {
            j1(j, true);
            TLMethod_messages_uninstallStickerSet tLMethod_messages_uninstallStickerSet = new TLMethod_messages_uninstallStickerSet();
            tLMethod_messages_uninstallStickerSet.stickerset = tL_inputStickerSetID;
            getConnectionsManager().sendRequest(tLMethod_messages_uninstallStickerSet, new RequestDelegate() { // from class: n37
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    cn.g3(new hk4((Object) i57.this, (Object) stickerSet, (int) i3, (byte) 8));
                }
            });
            return;
        }
        TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
        tLMethod_messages_installStickerSet.stickerset = tL_inputStickerSetID;
        tLMethod_messages_installStickerSet.archived = i == 1;
        i1(stickerSet.id, true);
        getConnectionsManager().sendRequest(tLMethod_messages_installStickerSet, new RequestDelegate() { // from class: m37
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                final i57 i57Var = i57.this;
                final TLRPC.StickerSet stickerSet2 = stickerSet;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final TLRPC.Document document2 = document;
                cn.g3(new Runnable() { // from class: t37
                    @Override // java.lang.Runnable
                    public final void run() {
                        i57 i57Var2 = i57.this;
                        jv6 jv6Var = i57Var2.X;
                        TLRPC.StickerSet stickerSet3 = stickerSet2;
                        jv6Var.l(stickerSet3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            i57Var2.E1(eVar3, z3, b3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                        i57Var2.e1(b3, false, false, true, new e47(i57Var2, stickerSet3, (byte) 0));
                        if (tL_error == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            TLRPC.Document document3 = document2;
                            if (frameLayout3 != null) {
                                u51.f(frameLayout3, new dmb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                u51.g(eVar3, new dmb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            }
                        }
                    }
                });
            }
        });
    }

    public final boolean m(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0013, B:8:0x0031, B:10:0x0035, B:11:0x0044, B:13:0x004d, B:17:0x005f, B:19:0x0066, B:21:0x007b, B:26:0x00b8, B:28:0x00d1, B:29:0x00da, B:31:0x00d6, B:34:0x00bd, B:35:0x00c6, B:37:0x00ca, B:40:0x008a, B:42:0x0090, B:43:0x00a0, B:45:0x00a6), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0013, B:8:0x0031, B:10:0x0035, B:11:0x0044, B:13:0x004d, B:17:0x005f, B:19:0x0066, B:21:0x007b, B:26:0x00b8, B:28:0x00d1, B:29:0x00da, B:31:0x00d6, B:34:0x00bd, B:35:0x00c6, B:37:0x00ca, B:40:0x008a, B:42:0x0090, B:43:0x00a0, B:45:0x00a6), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(int i, long j) {
        TLRPC.Chat O0;
        TLRPC.User b22;
        String m;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26) {
                ArrayList arrayList = new ArrayList();
                if (i == 0) {
                    arrayList.add("sdid_" + j);
                    arrayList.add("ndid_" + j);
                }
                if (i == i2) {
                    arrayList.add("bdid_" + j);
                }
                g2b.p(a.b, arrayList);
                if (i3 >= 30) {
                    wfa.e(a.b.getSystemService(wfa.k())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            TLRPC.User user = null;
            if (im3.B(j)) {
                TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
                if (c1 == null) {
                    return;
                } else {
                    b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
                }
            } else {
                if (!im3.D(j)) {
                    if (im3.y(j)) {
                        O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (user == null) {
                            m = i == 0 ? h03.m(0, user.first_name, user.last_name) : i == i2 ? user.first_name : "";
                        } else if (O0 == null) {
                            return;
                        } else {
                            m = O0.title;
                        }
                        Intent L = i != 0 ? L(j) : K(j);
                        Intent intent = new Intent();
                        intent.putExtra("android.intent.extra.shortcut.INTENT", L);
                        intent.putExtra("android.intent.extra.shortcut.NAME", m);
                        intent.putExtra("duplicate", false);
                        intent.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
                        a.b.sendBroadcast(intent);
                    }
                    return;
                }
                b22 = getMessagesController().b2(Long.valueOf(j));
            }
            user = b22;
            O0 = null;
            if (user == null) {
            }
            if (i != 0) {
            }
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", L);
            intent2.putExtra("android.intent.extra.shortcut.NAME", m);
            intent2.putExtra("duplicate", false);
            intent2.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
            a.b.sendBroadcast(intent2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        jv6 jv6Var = new jv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            jv6Var.k(user.id, user);
        }
        jv6 jv6Var2 = new jv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            jv6Var2.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            cn.g3(new j37((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) jv6Var, (Object) jv6Var2, (byte) 0));
            return null;
        }
        cn.g3(new gi((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
            if ((qh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                i4++;
            }
            jv6 jv6Var3 = jv6Var2;
            int i6 = i4;
            arrayList4.add(new qh7(this.currentAccount, message, jv6Var, jv6Var3, false, i6 < 30));
            i5++;
            jv6Var2 = jv6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_messages_stickerSet n0(final TLRPC.InputStickerSet inputStickerSet, final Integer num, final boolean z, boolean z2, final cxc cxcVar) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        if (inputStickerSet != null) {
            boolean z3 = inputStickerSet instanceof TLRPC.TL_inputStickerSetID;
            if (z3) {
                long j = inputStickerSet.id;
                jv6 jv6Var = this.M;
                if (jv6Var.d(j)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) jv6Var.f(inputStickerSet.id);
                    if (tL_messages_stickerSet != null) {
                        if (!z2 && cxcVar != null) {
                            cxcVar.a(tL_messages_stickerSet);
                        }
                        return tL_messages_stickerSet;
                    }
                    final String z0 = z0(inputStickerSet);
                    HashSet hashSet = this.M0;
                    if (cxcVar != null || !hashSet.contains(z0)) {
                        hashSet.add(z0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: d47
                                public final /* synthetic */ i57 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
                                    int intValue;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5;
                                    int intValue2;
                                    byte b3 = b;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b3) {
                                        case 0:
                                            final i57 i57Var = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                                            try {
                                                sQLiteCursor = i57Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(inputStickerSet2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    tL_messages_stickerSet2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                tL_messages_stickerSet2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                tL_messages_stickerSet2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        tL_messages_stickerSet2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            rk4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            tL_messages_stickerSet3 = null;
                                                            final byte b4 = 1;
                                                            final String str2 = z0;
                                                            final cxc cxcVar2 = cxcVar;
                                                            final boolean z4 = z;
                                                            cn.g3(new Runnable() { // from class: k47
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet2;
                                                                    boolean z5 = z4;
                                                                    final cxc cxcVar3 = cxcVar2;
                                                                    final String str3 = str2;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final i57 i57Var2 = i57Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = i57Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    i57Var2.Q(inputStickerSet3, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet;
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            byte b8 = b6;
                                                                                            cxc cxcVar4 = cxcVar3;
                                                                                            String str4 = str3;
                                                                                            i57 i57Var3 = i57Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str3);
                                                                                if (cxcVar3 != null) {
                                                                                    cxcVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    i57Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    i57Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = i57Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    i57Var2.Q(inputStickerSet3, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            cxc cxcVar4 = cxcVar3;
                                                                                            String str4 = str3;
                                                                                            i57 i57Var3 = i57Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str3);
                                                                                if (cxcVar3 != null) {
                                                                                    cxcVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    i57Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    i57Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            tL_messages_stickerSet3 = tL_messages_stickerSet2;
                                            final byte b42 = 1;
                                            final String str22 = z0;
                                            final cxc cxcVar22 = cxcVar;
                                            final boolean z42 = z;
                                            cn.g3(new Runnable() { // from class: k47
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet2;
                                                    boolean z5 = z42;
                                                    final cxc cxcVar3 = cxcVar22;
                                                    final String str3 = str22;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final i57 i57Var2 = i57Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = i57Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    i57Var2.Q(inputStickerSet3, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            cxc cxcVar4 = cxcVar3;
                                                                            String str4 = str3;
                                                                            i57 i57Var3 = i57Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3);
                                                                if (cxcVar3 != null) {
                                                                    cxcVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    i57Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    i57Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = i57Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    i57Var2.Q(inputStickerSet3, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            cxc cxcVar4 = cxcVar3;
                                                                            String str4 = str3;
                                                                            i57 i57Var3 = i57Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3);
                                                                if (cxcVar3 != null) {
                                                                    cxcVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    i57Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    i57Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final i57 i57Var2 = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet;
                                            try {
                                                sQLiteCursor2 = i57Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", inputStickerSet3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    tL_messages_stickerSet4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                tL_messages_stickerSet4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                tL_messages_stickerSet4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        tL_messages_stickerSet4 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                rk4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        tL_messages_stickerSet4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            tL_messages_stickerSet5 = null;
                                                            final byte b5 = 0;
                                                            final String str3 = z0;
                                                            final cxc cxcVar3 = cxcVar;
                                                            final boolean z5 = z;
                                                            cn.g3(new Runnable() { // from class: k47
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                                    boolean z52 = z5;
                                                                    final cxc cxcVar32 = cxcVar3;
                                                                    final String str32 = str3;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final i57 i57Var22 = i57Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            cxc cxcVar4 = cxcVar32;
                                                                                            String str4 = str32;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str32);
                                                                                if (cxcVar32 != null) {
                                                                                    cxcVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            cxc cxcVar4 = cxcVar32;
                                                                                            String str4 = str32;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str32);
                                                                                if (cxcVar32 != null) {
                                                                                    cxcVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            tL_messages_stickerSet5 = tL_messages_stickerSet4;
                                            final byte b52 = 0;
                                            final String str32 = z0;
                                            final cxc cxcVar32 = cxcVar;
                                            final boolean z52 = z;
                                            cn.g3(new Runnable() { // from class: k47
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                    boolean z522 = z52;
                                                    final cxc cxcVar322 = cxcVar32;
                                                    final String str322 = str32;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final i57 i57Var22 = i57Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            cxc cxcVar4 = cxcVar322;
                                                                            String str4 = str322;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (cxcVar322 != null) {
                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            cxc cxcVar4 = cxcVar322;
                                                                            String str4 = str322;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (cxcVar322 != null) {
                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetShortName) {
                            final byte b3 = 1;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: d47
                                public final /* synthetic */ i57 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet3;
                                    int intValue;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4;
                                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5;
                                    int intValue2;
                                    byte b32 = b3;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b32) {
                                        case 0:
                                            final i57 i57Var = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                                            try {
                                                sQLiteCursor = i57Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(inputStickerSet2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    tL_messages_stickerSet2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                tL_messages_stickerSet2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                tL_messages_stickerSet2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        tL_messages_stickerSet2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            rk4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            tL_messages_stickerSet3 = null;
                                                            final byte b42 = 1;
                                                            final String str22 = z0;
                                                            final cxc cxcVar22 = cxcVar;
                                                            final boolean z42 = z;
                                                            cn.g3(new Runnable() { // from class: k47
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet2;
                                                                    boolean z522 = z42;
                                                                    final cxc cxcVar322 = cxcVar22;
                                                                    final String str322 = str22;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final i57 i57Var22 = i57Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            cxc cxcVar4 = cxcVar322;
                                                                                            String str4 = str322;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (cxcVar322 != null) {
                                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            cxc cxcVar4 = cxcVar322;
                                                                                            String str4 = str322;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (cxcVar322 != null) {
                                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            tL_messages_stickerSet3 = tL_messages_stickerSet2;
                                            final byte b422 = 1;
                                            final String str222 = z0;
                                            final cxc cxcVar222 = cxcVar;
                                            final boolean z422 = z;
                                            cn.g3(new Runnable() { // from class: k47
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet2;
                                                    boolean z522 = z422;
                                                    final cxc cxcVar322 = cxcVar222;
                                                    final String str322 = str222;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final i57 i57Var22 = i57Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            cxc cxcVar4 = cxcVar322;
                                                                            String str4 = str322;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (cxcVar322 != null) {
                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            cxc cxcVar4 = cxcVar322;
                                                                            String str4 = str322;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (cxcVar322 != null) {
                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final i57 i57Var2 = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet;
                                            try {
                                                sQLiteCursor2 = i57Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", inputStickerSet3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    tL_messages_stickerSet4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                tL_messages_stickerSet4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                tL_messages_stickerSet4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        tL_messages_stickerSet4 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                rk4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        tL_messages_stickerSet4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            tL_messages_stickerSet5 = null;
                                                            final byte b52 = 0;
                                                            final String str32 = z0;
                                                            final cxc cxcVar32 = cxcVar;
                                                            final boolean z52 = z;
                                                            cn.g3(new Runnable() { // from class: k47
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                                    boolean z522 = z52;
                                                                    final cxc cxcVar322 = cxcVar32;
                                                                    final String str322 = str32;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final i57 i57Var22 = i57Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            cxc cxcVar4 = cxcVar322;
                                                                                            String str4 = str322;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (cxcVar322 != null) {
                                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = i57Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                                        @Override // vwc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            cxc cxcVar4 = cxcVar322;
                                                                                            String str4 = str322;
                                                                                            i57 i57Var3 = i57Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    i57Var3.M0.remove(str4);
                                                                                                    if (cxcVar4 != null) {
                                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (cxcVar322 != null) {
                                                                                    cxcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    tL_messages_stickerSet4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            tL_messages_stickerSet5 = tL_messages_stickerSet4;
                                            final byte b522 = 0;
                                            final String str322 = z0;
                                            final cxc cxcVar322 = cxcVar;
                                            final boolean z522 = z;
                                            cn.g3(new Runnable() { // from class: k47
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                    boolean z5222 = z522;
                                                    final cxc cxcVar3222 = cxcVar322;
                                                    final String str3222 = str322;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final i57 i57Var22 = i57Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            cxc cxcVar4 = cxcVar3222;
                                                                            String str4 = str3222;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3222);
                                                                if (cxcVar3222 != null) {
                                                                    cxcVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    i57Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = i57Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    i57Var22.Q(inputStickerSet32, new vwc() { // from class: j27
                                                                        @Override // vwc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            cxc cxcVar4 = cxcVar3222;
                                                                            String str4 = str3222;
                                                                            i57 i57Var3 = i57Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    i57Var3.M0.remove(str4);
                                                                                    if (cxcVar4 != null) {
                                                                                        cxcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        i57Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        i57Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        i57Var3.Z1(tL_messages_stickerSet7);
                                                                                        i57Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3222);
                                                                if (cxcVar3222 != null) {
                                                                    cxcVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    i57Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    i57Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                i57Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (z) {
                            hashSet.remove(z0);
                            return null;
                        }
                        Q(inputStickerSet, new ix0((Object) this, z0, (Object) cxcVar, (Object) inputStickerSet, (byte) 12));
                        return null;
                    }
                }
            }
            if ((inputStickerSet instanceof TLRPC.TL_inputStickerSetShortName) && (str = inputStickerSet.short_name) != null) {
                String lowerCase = str.toLowerCase();
                ConcurrentHashMap concurrentHashMap = this.R;
                if (concurrentHashMap.containsKey(lowerCase)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) concurrentHashMap.get(inputStickerSet.short_name.toLowerCase());
                    if (tL_messages_stickerSet != null) {
                    }
                }
            }
            if ((!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) || (tL_messages_stickerSet = this.S) == null) && (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses) || (tL_messages_stickerSet = this.T) == null)) {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null) {
            }
        }
        return null;
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !ml6.e(8200) || this.currentAccount != yuc.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList2.get(i);
            o1(tz5.b(tL_availableReaction.activate_animation), 0);
            o1(tz5.b(tL_availableReaction.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            o1(tz5.b(((TLRPC.TL_availableReaction) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void n2(long j, TL_update.TL_updateBotCommands tL_updateBotCommands) {
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(tL_updateBotCommands.bot_id + "_" + j);
        if (botInfo != null) {
            botInfo.commands = tL_updateBotCommands.commands;
            getNotificationCenter().k(v28.F0, botInfo, 0);
        }
        getMessagesStorage().a.b(new dp6((Object) this, (Object) tL_updateBotCommands, j, (byte) 2));
    }

    public final void o(ArrayList arrayList, jv6 jv6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        jv6 jv6Var2 = new jv6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            jv6Var2.k(user.id, user);
        }
        jv6 jv6Var3 = new jv6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            jv6Var3.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new qh7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), jv6Var2, jv6Var3, false, false));
        }
        cn.g3(new ov0(this, arrayList2, z, arrayList3, arrayList4, jv6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet o0(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        return n0(inputStickerSet, null, z, false, null);
    }

    public final void o1(tz5 tz5Var, int i) {
        getFileLoader().Y(tz5Var, null, null, i, 11);
    }

    public final void o2() {
        qh7 qh7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            qh7 qh7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            qh7 qh7Var3 = (qh7) arrayList3.get(i);
            if ((!qh7Var3.J2() || qh7Var3.V2) && !hashSet.contains(Integer.valueOf(qh7Var3.i1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((qh7) arrayList2.get(i3)).i1() == qh7Var3.i1()) {
                        qh7Var2 = (qh7) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (qh7Var2 != null) {
                    qh7Var3.O(qh7Var2);
                    qh7Var3.z0 = qh7Var2.z0;
                    qh7Var3.y0 = qh7Var2.y0;
                }
                qh7Var3.p2 = true;
                arrayList.add(qh7Var3);
                hashSet.add(Integer.valueOf(qh7Var3.i1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            qh7 qh7Var4 = (qh7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(qh7Var4.i1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        qh7Var = null;
                        break;
                    } else {
                        if (((qh7) arrayList2.get(i5)).i1() == qh7Var4.i1()) {
                            qh7Var = (qh7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (qh7Var != null) {
                    qh7Var4.O(qh7Var);
                    qh7Var4.z0 = qh7Var.z0;
                    qh7Var4.y0 = qh7Var.y0;
                }
                qh7Var4.p2 = true;
                arrayList.add(qh7Var4);
                hashSet.add(Integer.valueOf(qh7Var4.i1()));
            }
        }
    }

    public final void p() {
        int h = g2b.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (xwa.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((TLRPC.TL_topPeer) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new r47((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet p0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new j3a(str, this.currentAccount));
        i3a i3aVar = this.D0;
        i3aVar.getClass();
        h3a h3aVar = new h3a();
        h3aVar.b = str;
        int i = i3aVar.d;
        i3aVar.d = i + 1;
        h3aVar.c = i;
        h3aVar.d = true;
        i3aVar.e.add(h3aVar);
    }

    public final TLRPC.TL_messages_stickerSet q0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(tz5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(TLRPC.Message message) {
        r2(message, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = s(j, stickerSet.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet r0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        boolean z = this.G0;
        byte b = 3;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
            tLMethod_messages_getStickers.emoticon = s24.c("⭐").concat(s24.c("⭐"));
            tLMethod_messages_getStickers.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getStickers, new f27(this, b));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (qh7.i4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.c0(tz5.b(document), null, null, "webp", null, 1);
                sz5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.a0(tz5.d(qh7.J1(document), document), null, null, null, "tgs", null, 1);
                sz5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void r2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document J0 = qh7.J0(message);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = J0.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                        if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                            str = inputStickerSet.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.R.get(str);
            if (tL_messages_stickerSet == null) {
                if (z) {
                    cn.g3(new vt6((Object) this, (Object) message, (Object) str, (byte) 9));
                    return;
                } else {
                    s2(message, str);
                    return;
                }
            }
            int size = tL_messages_stickerSet.documents.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                if (document.id == J0.id && document.dc_id == J0.dc_id) {
                    message.stickerVerified = 1;
                    return;
                }
            }
        }
    }

    public final void s1(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        if (stickerSetCovered == null || (stickerSet = stickerSetCovered.set) == null || (y = mk4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
            return;
        }
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            if (stickerSetCovered.covers.isEmpty()) {
                return;
            } else {
                document = stickerSetCovered.covers.get(0);
            }
        }
        tz5 k = tz5.k(y, document, stickerSetCovered.set.thumb_version);
        if (k != null) {
            getFileLoader().Y(k, stickerSetCovered, k.p == 1 ? "tgs" : "webp", 3, 1);
        }
    }

    public final void s2(TLRPC.Message message, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = qh7.n1(message);
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new y27(this, str, (byte) 0));
    }

    public final String t0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        jv6[] jv6VarArr = this.x0;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) jv6VarArr[0].f(j);
        if (stickerSetCovered != null) {
            return stickerSetCovered.set.short_name;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) jv6VarArr[1].f(j);
        if (stickerSetCovered2 != null) {
            return stickerSetCovered2.set.short_name;
        }
        return null;
    }

    public final void t1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        tz5 k;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || (y = mk4.y(stickerSet.thumbs, 90, false, null, false)) == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty() || (k = tz5.k(y, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().Y(k, tL_messages_stickerSet, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void u1(int i, TLRPC.TL_messages_allStickers tL_messages_allStickers, Runnable runnable) {
        final jv6 jv6Var;
        final TLRPC.TL_messages_allStickers tL_messages_allStickers2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (tL_messages_allStickers.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, runnable);
            return;
        }
        i57 i57Var = this;
        int i4 = i;
        jv6 jv6Var2 = new jv6();
        int i5 = 0;
        while (i5 < tL_messages_allStickers.sets.size()) {
            final TLRPC.StickerSet stickerSet = tL_messages_allStickers.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) i57Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    jv6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (jv6Var2.m() == tL_messages_allStickers.sets.size()) {
                        i57Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    }
                    jv6Var = jv6Var2;
                    tL_messages_allStickers2 = tL_messages_allStickers;
                    i3 = i5;
                    i5 = i3 + 1;
                    jv6Var2 = jv6Var;
                    tL_messages_allStickers = tL_messages_allStickers2;
                }
            }
            arrayList.add(null);
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetID;
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = i57Var.getConnectionsManager();
            final int i6 = i4;
            final i57 i57Var2 = i57Var;
            jv6Var = jv6Var2;
            tL_messages_allStickers2 = tL_messages_allStickers;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: t47
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    cn.g3(new sr3(i57.this, tLObject, arrayList, i3, jv6Var, stickerSet, tL_messages_allStickers2, i6));
                }
            };
            i57Var = i57Var2;
            i4 = i6;
            connectionsManager.sendRequest(tLMethod_messages_getStickerSet, requestDelegate);
            i5 = i3 + 1;
            jv6Var2 = jv6Var;
            tL_messages_allStickers = tL_messages_allStickers2;
        }
        runnable.run();
    }

    public final boolean v() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void v1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        cn.g3(new x27(this, str, (byte) 5));
        Utilities.d.b(new i47(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        cn.g3(new g47(this, z, (byte) 0));
        Utilities.d.b(new Runnable() { // from class: h47
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0033, code lost:
            
                if (r4 == 0) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0025, code lost:
            
                if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r8) < 3600) goto L23;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j3;
                boolean z4;
                i57 i57Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                i57 i57Var2 = i57.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    i57Var = i57Var2;
                    cn.h3(new k91(i57Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    i57Var = i57Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    i57 i57Var3 = i57Var;
                    cn.g3(new w27(i57Var3, z4, i4, objArr == true ? 1 : 0));
                    i57Var3.L1(z4, null, null, i4, 0L, z9);
                    return;
                }
                i57 i57Var4 = i57Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final jv6 jv6Var = new jv6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i5);
                        arrayList4.add(stickerSetCovered);
                        jv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    }
                    final ArrayList arrayList5 = arrayList2;
                    if (z7) {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                    } else {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                        i57Var4.L1(z5, arrayList4, arrayList5, i3, j4, z6);
                        i57Var4 = i57Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final i57 i57Var5 = i57Var4;
                    cn.g3(new Runnable() { // from class: v27
                        @Override // java.lang.Runnable
                        public final void run() {
                            i57 i57Var6 = i57.this;
                            ArrayList[] arrayListArr = i57Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            i57Var6.x0[z12 ? 1 : 0] = jv6Var;
                            i57Var6.w0[z12 ? 1 : 0] = arrayList4;
                            i57Var6.t0[z12 ? 1 : 0] = j6;
                            i57Var6.u0[z12 ? 1 : 0] = i6;
                            i57Var6.v0 = z10;
                            i57Var6.d1(z12 ? 6 : 3, true, false);
                            i57Var6.getNotificationCenter().k(z12 ? v28.C0 : v28.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
        });
    }

    public final void x(boolean z) {
        byte b = 0;
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Z0(false, true, false, 2);
        Z0(false, true, false, 3);
        Z0(false, false, true, 7);
        A();
        z();
        D();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            I0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            V0(true);
        }
        C();
        F();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiGenericAnimations();
            getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new f27(this, b));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        TLRPC.TL_topPeer tL_topPeer;
        if (getUserConfig().Z) {
            yuc userConfig = getUserConfig();
            int i = z ? userConfig.J : userConfig.I;
            int max = i != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i) : 60;
            ArrayList arrayList = z ? this.o1 : this.n1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    tL_topPeer = null;
                    break;
                }
                tL_topPeer = (TLRPC.TL_topPeer) arrayList.get(i3);
                if (tL_topPeer.peer.user_id == j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (tL_topPeer == null) {
                tL_topPeer = new TLRPC.TL_topPeer();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_topPeer.peer = tL_peerUser;
                tL_peerUser.user_id = j;
                arrayList.add(tL_topPeer);
            }
            tL_topPeer.rating = Math.exp(max / getMessagesController().X2) + tL_topPeer.rating;
            Collections.sort(arrayList, new gm6((byte) 5));
            if (arrayList.size() > 20) {
                pl4.v(1, arrayList);
            }
            getMessagesStorage().a.b(new x37(this, j, z ? 3 : 1, tL_topPeer.rating));
            getNotificationCenter().k(z ? v28.W0 : v28.V0, new Object[0]);
        }
    }

    public final void x1(final TLRPC.messages_Messages messages_messages, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        if (e41.a) {
            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
            int size = arrayList2 != null ? arrayList2.size() : 0;
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(size);
            sb.append(" did ");
            j4 = j;
            sb.append(j4);
            sb.append(" topicId ");
            sb.append(j3);
            sb.append(" count = ");
            i9 = i;
            i10 = i3;
            yw2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            yw2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            yw2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            rk4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = messages_messages.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (messages_messages.messages.size() <= 1 && i4 != 0)) && !im3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                sz5.T(messages_messages.messages);
                getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                getMessagesStorage().a.b(new s37(this, i4, messages_messages.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: v47
                @Override // java.lang.Runnable
                public final void run() {
                    TLRPC.messages_Messages messages_messages2;
                    i57 i57Var;
                    jv6 jv6Var = new jv6();
                    int i13 = 0;
                    while (true) {
                        messages_messages2 = messages_messages;
                        if (i13 >= messages_messages2.users.size()) {
                            break;
                        }
                        TLRPC.User user = messages_messages2.users.get(i13);
                        jv6Var.k(user.id, user);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = messages_messages2.messages.size();
                        i57Var = i57.this;
                        if (i14 >= size2) {
                            break;
                        }
                        qh7 qh7Var = new qh7(i57Var.currentAccount, messages_messages2.messages.get(i14), jv6Var, (jv6) null, true, false);
                        qh7Var.R();
                        arrayList3.add(qh7Var);
                        i14++;
                    }
                    i57Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    d37 d37Var = new d37(i57Var, messages_messages2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (i57Var.getMessagesController().o4.v(j5)) {
                        i57Var.getMessagesStorage().a.b(new vt6(i57Var, arrayList3, d37Var, (byte) 10));
                    } else {
                        d37Var.run();
                    }
                }
            });
        }
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            TLRPC.TL_messages_stickerSet r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.s0 || System.currentTimeMillis() - getUserConfig().m0 < 86400000) {
            return;
        }
        this.s0 = true;
        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
        tLMethod_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons();
        getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new f27(this, (byte) 6));
    }

    public final void y0(long j) {
        TLRPC.User b22;
        if (!getUserConfig().Z || !im3.D(j) || (b22 = getMessagesController().b2(Long.valueOf(j))) == null || b22.bot || b22.self) {
            return;
        }
        getMessagesStorage().a.b(new g37(this, j, (byte) 2));
    }

    public final void y1(TLRPC.TL_attachMenuBots tL_attachMenuBots, long j, int i, boolean z) {
        boolean z2;
        if (tL_attachMenuBots != null && i != 0) {
            this.b = tL_attachMenuBots;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        byte b = 0;
        if (tL_attachMenuBots != null) {
            if (!z) {
                getMessagesStorage().q1(tL_attachMenuBots.users, null, true, true);
            }
            getMessagesController().p4(tL_attachMenuBots.users, z);
            cn.g3(new i27(this, b));
            z2 = false;
            for (int i3 = 0; i3 < tL_attachMenuBots.bots.size(); i3++) {
                if (tL_attachMenuBots.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    tL_attachMenuBots.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new vk7((Object) this, (Object) tL_attachMenuBots, j, i, (byte) 7));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            I0(false, true, null);
        }
    }

    public final void z() {
        if (this.A0[1]) {
            return;
        }
        if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
            O0(true, true);
        }
    }

    public final void z1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.H = tL_help_premiumPromo;
            this.J = i;
            getMessagesController().p4(tL_help_premiumPromo.users, z);
            cn.g3(new i27(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new tf5((Object) this, (Object) tL_help_premiumPromo, i, (byte) 9));
            }
            this.I = false;
        } else if (tL_help_premiumPromo == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            V0(false);
        } else {
            this.I = false;
        }
    }
}
