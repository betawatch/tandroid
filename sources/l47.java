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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l47 extends kh0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile l47[] c2 = new l47[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final al6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final cu6 C1;
    public final t2a D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final cu6 E1;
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
    public final cu6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final cu6 M;
    public final HashSet M0;
    public boolean M1;
    public final cu6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public TLRPC.TL_emojiList P1;
    public final cu6 Q;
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
    public vk9 U0;
    public final cu6 U1;
    public final cu6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final cu6 X;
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
    public cu6 g0;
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
    public final cu6 t1;
    public final int[] u0;
    public final cu6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final cu6 w1;
    public int x;
    public final cu6[] x0;
    public final cu6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final cu6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new al6((byte) 10);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public l47(int i) {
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
        this.L = new cu6[]{new cu6(), new cu6(), new cu6(), new cu6(), new cu6(), new cu6()};
        this.M = new cu6();
        this.N = new cu6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new cu6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new cu6();
        this.W = new HashSet();
        this.X = new cu6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new cu6();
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
        this.x0 = new cu6[]{new cu6(), new cu6()};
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
        this.t1 = new cu6();
        this.u1 = new cu6();
        this.w1 = new cu6();
        this.x1 = new cu6();
        this.y1 = new cu6();
        this.B1 = new HashMap();
        this.C1 = new cu6();
        this.D1 = new HashMap();
        this.E1 = new cu6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new cu6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = fr1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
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
                        cu6 cu6Var = (cu6) this.x1.f(longValue);
                        if (cu6Var == null) {
                            cu6Var = new cu6();
                            this.x1.k(longValue, cu6Var);
                        }
                        cu6Var.k(key.startsWith("t_") ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                cu6 cu6Var2 = (cu6) this.y1.f(longValue);
                if (cu6Var2 == null) {
                    cu6Var2 = new cu6();
                    this.y1.k(longValue, cu6Var2);
                }
                cu6Var2.k(z ? Utilities.z(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new z27(this, arrayList, b));
        }
        e1("tg_placeholders_android", false, true);
        SharedPreferences l2 = fr1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new xh2(a54.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.v(l2.getString("theme_" + i4, "")));
            try {
                a54 c = a54.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new xh2(c));
                }
                ki2.s.b(new a15(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        X0(false);
        I0(false);
        I0(true);
        this.D0 = new t2a(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A(int i, ArrayList arrayList, boolean z) {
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

    public static boolean A0(TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        if (inputaicomposestyle != null) {
            return inputaicomposestyle.tone == null && TextUtils.isEmpty(inputaicomposestyle.to_lang) && !inputaicomposestyle.emojify;
        }
        return true;
    }

    public static boolean B0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String l = ny6.l(j, i == 0 ? "sdid_" : "bdid_");
            List l2 = s1b.l(a.b);
            for (int i3 = 0; i3 < l2.size(); i3++) {
                if (((n1b) l2.get(i3)).b.equals(l)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle L(CharacterStyle characterStyle, a5c a5cVar, a5c a5cVar2, boolean z) {
        a5c a5cVar3 = new a5c(a5cVar);
        if (a5cVar2 != null) {
            if (z) {
                a5cVar3.c(a5cVar2);
            } else {
                a5cVar3.a = a5cVar2.a;
                a5cVar3.d = a5cVar2.d;
            }
        }
        if (characterStyle instanceof b5c) {
            return new b5c(a5cVar3, 0);
        }
        if (characterStyle instanceof frc) {
            return new frc(((frc) characterStyle).getURL(), a5cVar3);
        }
        return null;
    }

    public static boolean M(ArrayList arrayList, ArrayList arrayList2) {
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

    public static void O1(ArrayList arrayList) {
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

    public static ArrayList W0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void W1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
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
            for (cn cnVar : (cn[]) spannable.getSpans(0, spannable.length(), cn.class)) {
                if (cnVar != null) {
                    spannable.removeSpan(cnVar);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(tL_messageEntityCustomEmoji.document != null ? new cn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new cn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static TLRPC.TL_inputStickerSetID b0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return null;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        return tL_inputStickerSetID;
    }

    public static TLRPC.TL_inputStickerSetItem c0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_inputStickerSetItem.document = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        tL_inputDocument.file_reference = document.file_reference;
        tL_inputStickerSetItem.emoji = str;
        return tL_inputStickerSetItem;
    }

    public static l47 d0(int i) {
        l47 l47Var;
        l47 l47Var2 = c2[i];
        if (l47Var2 != null) {
            return l47Var2;
        }
        synchronized (d2) {
            l47Var = c2[i];
            if (l47Var == null) {
                l47[] l47VarArr = c2;
                l47 l47Var3 = new l47(i);
                l47VarArr[i] = l47Var3;
                l47Var = l47Var3;
            }
        }
        return l47Var;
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(b5c b5cVar, int i, int i3, Spannable spannable, boolean z) {
        a5c a5cVar;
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
                    a5c a5cVar2 = b5cVar != null ? b5cVar.b : new a5c();
                    if (characterStyle instanceof b5c) {
                        a5cVar = ((b5c) characterStyle).b;
                    } else if (characterStyle instanceof frc) {
                        a5cVar = ((frc) characterStyle).a;
                        if (a5cVar == null) {
                            a5cVar = new a5c();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (a5cVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(L(characterStyle, a5cVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (b5cVar != null) {
                                    spannable.setSpan(L(characterStyle, a5cVar, a5cVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(L(characterStyle, a5cVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (b5cVar != null) {
                                            spannable.setSpan(L(characterStyle, a5cVar, a5cVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(L(characterStyle, a5cVar, a5cVar2, z), spanStart, spanEnd, 33);
                            if (b5cVar != null) {
                                spannable.setSpan(new b5c(new a5c(a5cVar2), i7), spanEnd, i6, 33);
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
            if (b5cVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(b5cVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public static void g(ug7 ug7Var, Spannable spannable) {
        h(ug7Var.k.entities, ug7Var.v, spannable, -1);
    }

    public static CharSequence g2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList u0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (b5c b5cVar : (b5c[]) spannable.getSpans(0, spannable.length(), b5c.class)) {
            spannable.removeSpan(b5cVar);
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
                Collections.sort(arrayList3, new al6((byte) 9));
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
                            a5c a5cVar = new a5c();
                            int i13 = messageEntity2.offset;
                            a5cVar.b = i13;
                            a5cVar.c = Math.min(messageEntity2.length, charSequence.length() - a5cVar.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                a5cVar.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                a5cVar.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                a5cVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                a5cVar.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                a5cVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 4;
                                a5cVar.a = 4;
                            } else {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    a5cVar.a = 128;
                                    a5cVar.d = messageEntity2;
                                }
                                i7 = 64;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                a5cVar.a = i7;
                            }
                            a5cVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (a5cVar.b < a5cVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(a5cVar);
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
                                    a5c a5cVar2 = (a5c) arrayList4.get(i14);
                                    int i15 = a5cVar.b;
                                    i3 = i8;
                                    int i16 = a5cVar2.b;
                                    if (i15 > i16) {
                                        int i17 = a5cVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (a5cVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            a5c a5cVar3 = new a5c(a5cVar);
                                            a5cVar3.c(a5cVar2);
                                            a5cVar3.c = a5cVar2.c;
                                            i14++;
                                            arrayList4.add(i14, a5cVar3);
                                            size3++;
                                            int i18 = a5cVar.b;
                                            a5cVar.b = a5cVar2.c;
                                            a5cVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            a5c a5cVar4 = new a5c(a5cVar);
                                            a5cVar4.c(a5cVar2);
                                            arrayList4.add(i14 + 1, a5cVar4);
                                            a5c a5cVar5 = new a5c(a5cVar2);
                                            a5cVar5.b = a5cVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, a5cVar5);
                                            size3 += 2;
                                            int i182 = a5cVar.b;
                                            a5cVar.b = a5cVar2.c;
                                            a5cVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = a5cVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = a5cVar2.c;
                                            if (i19 == i20) {
                                                a5cVar2.c(a5cVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                a5c a5cVar6 = new a5c(a5cVar);
                                                a5cVar6.b = a5cVar2.c;
                                                i14++;
                                                arrayList4.add(i14, a5cVar6);
                                                size3++;
                                                a5cVar2.c(a5cVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                a5c a5cVar7 = new a5c(a5cVar2);
                                                a5cVar7.c(a5cVar);
                                                a5cVar7.c = a5cVar.c;
                                                i14++;
                                                arrayList4.add(i14, a5cVar7);
                                                size3++;
                                                a5cVar2.b = a5cVar.c;
                                            }
                                            a5cVar.c = i16;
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
                            a5c a5cVar8 = (a5c) arrayList4.get(i21);
                            int i22 = a5cVar8.b;
                            if (i22 >= 0 && i22 < (i4 = a5cVar8.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            }
            u0 = arrayList2 != null ? arrayList2 : u0(arrayList, charSequence, i);
        } else {
            u0 = u0(arrayList, charSequence, i);
            i3 = 1;
        }
        for (int i23 = 0; i23 < Math.min(1000, u0.size()); i23++) {
            a5c a5cVar9 = (a5c) u0.get(i23);
            f(new b5c(a5cVar9, 0), a5cVar9.b, a5cVar9.c, spannable, i3);
        }
    }

    public static int h0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia o1 = ug7.o1(message);
        if (o1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (o1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (!(o1 instanceof TLRPC.TL_messageMediaDocument)) {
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
        TLRPC.Document document = o1.document;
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

    public static void i(TLRPC.DraftMessage draftMessage, SpannableString spannableString) {
        h(draftMessage.entities, draftMessage.message, spannableString, v18.m4);
    }

    public static boolean j(TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        return (A0(inputaicomposestyle) || A0(inputaicomposestyle2)) ? A0(inputaicomposestyle) == A0(inputaicomposestyle2) : inputaicomposestyle.emojify == inputaicomposestyle2.emojify && TextUtils.equals(inputaicomposestyle.to_lang, inputaicomposestyle2.to_lang) && TL_aicompose.InputAiComposeTone.equals(inputaicomposestyle.tone, inputaicomposestyle2.tone);
    }

    public static TLRPC.TL_attachMenuBotIcon l0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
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

    public static CharSequence l1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, h35 h35Var) {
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
                        if (cm.C1(start, end, i5, messageEntity2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i6 = messageEntity2.offset + messageEntity2.length;
                            if (!cm.C1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i6)) {
                                if (!cm.C1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i6)) {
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
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) h35Var.m(null);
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

    public static void o1(ImageReceiver imageReceiver, qy5 qy5Var, String str) {
        if (fk6.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.c0(qy5Var, str, null, null, 0, 11);
        }
    }

    public static long p(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = r(j, document.id);
            }
        }
        return j;
    }

    public static long r(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long r0(TLRPC.Document document) {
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

    public static long s(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                if (!((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.archived) {
                    j = r(j, r3.hash);
                }
            }
        }
        return j;
    }

    public static boolean t(TLRPC.Message message) {
        boolean z = message instanceof TLRPC.TL_message_secret;
        if (!z || (!((ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) || ug7.Q4(message) || ug7.y3(message)) || ug7.o1(message).ttl_seconds == 0 || ug7.o1(message).ttl_seconds > 60)) {
            return (z || !(message instanceof TLRPC.TL_message) || (!((ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) || (ug7.o1(message) instanceof TLRPC.TL_messageMediaDocument)) || ug7.o1(message).ttl_seconds == 0)) && h0(message) != -1;
        }
        return false;
    }

    public static ArrayList u0(ArrayList arrayList, CharSequence charSequence, int i) {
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
            Collections.sort(arrayList3, new al6(b));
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
                        a5c a5cVar = new a5c();
                        a5cVar.b = i9;
                        a5cVar.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            a5cVar.a = 256;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                a5cVar.a = b;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i4 = 16;
                                a5cVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                a5cVar.a = 1;
                                i4 = 1;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i4 = 2;
                                a5cVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i4 = 4;
                                a5cVar.a = 4;
                            } else {
                                b = 64;
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    a5cVar.a = 64;
                                    a5cVar.d = messageEntity2;
                                } else {
                                    i4 = 128;
                                    a5cVar.a = 128;
                                    a5cVar.d = messageEntity2;
                                }
                            }
                            i4 = b;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            a5cVar.a = i4;
                        }
                        a5cVar.a = i4 & i;
                        arrayList4.add(a5cVar);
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
                            a5c a5cVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                a5c a5cVar3 = (a5c) arrayList4.get(i15);
                                if (a5cVar3.b <= i12 && a5cVar3.c >= i13) {
                                    if (a5cVar2 == null) {
                                        a5cVar2 = new a5c();
                                        a5cVar2.b = i12;
                                        a5cVar2.c = i13;
                                    }
                                    a5cVar2.a |= a5cVar3.a;
                                    TLRPC.MessageEntity messageEntity3 = a5cVar3.d;
                                    if (messageEntity3 != null && (a5cVar2.d == null || a5cVar3.b > i14)) {
                                        a5cVar2.d = messageEntity3;
                                        i14 = a5cVar3.b;
                                    }
                                }
                            }
                            if (a5cVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    a5c a5cVar4 = (a5c) y40.g(1, arrayList2);
                                    if (a5cVar4.c == a5cVar2.b && a5cVar4.a == a5cVar2.a && a5cVar4.d == a5cVar2.d) {
                                        a5cVar4.c = a5cVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(a5cVar2);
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

    public static boolean v(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLObject tLObject) {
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
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) && chat != null && !dg2.V(chat)) {
                return true;
            }
            if ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && chat != null && dg2.V(chat)) {
                return true;
            }
        }
        return false;
    }

    public static String y0(TLRPC.InputStickerSet inputStickerSet) {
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

    public final void A1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final l47 l47Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            l47Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: b47
                @Override // java.lang.Runnable
                public final void run() {
                    l47 l47Var2 = l47.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = l47Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? l47Var2.getMessagesController().d3 : (b == 3 || b == 7) ? v18.d3 : b == 2 ? l47Var2.getMessagesController().c3 : l47Var2.getMessagesController().b3;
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
                        pj4.g(e, true);
                    }
                }
            });
        } else {
            l47Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            cm.f3(new d47(l47Var, z3, i4, arrayList2));
        }
    }

    public final void B() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (this.p0 || System.currentTimeMillis() - getUserConfig().j0 < 86400000) {
            return;
        }
        this.p0 = true;
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new h17(this, (byte) 5));
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        cm.f3(new k43((Object) this, i, (byte) 25));
        Utilities.d.b(new qn2(this, z, arrayList, i3, j, i, runnable));
    }

    public final void C() {
        if (this.w || Math.abs((System.currentTimeMillis() / 1000) - this.x) < 3600) {
            return;
        }
        V0(true, null);
    }

    public final boolean C0(TLRPC.Document document) {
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

    public final void C1(long j, long j3, TLRPC.DraftMessage draftMessage) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (draftMessage != null && (inputaicomposestyle = draftMessage.ai_style) != null) {
            G1(j, inputaicomposestyle);
        } else if (j3 == 0) {
            G1(j, null);
        }
    }

    public final void D(int i) {
        if (this.Z[i]) {
            return;
        }
        if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
            c1(i, true, false);
        }
    }

    public final boolean D0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            return (z && this.P.contains(Long.valueOf(j))) ? false : true;
        }
        return false;
    }

    public final void D1(e eVar, boolean z, int i, TLRPC.TL_messages_stickerSetInstallResultArchive tL_messages_stickerSetInstallResultArchive) {
        int size = tL_messages_stickerSetInstallResultArchive.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(tL_messages_stickerSetInstallResultArchive.sets.get(i3).set.id);
        }
        F0(i, false);
        getNotificationCenter().k(v18.a1, tL_messages_stickerSetInstallResultArchive.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_stickerSetInstallResultArchive.sets;
        nmb nmbVar = new nmb(parentActivity);
        TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(0);
        boolean z2 = stickerSetCovered.set.masks;
        ee eeVar = nmbVar.a;
        if (z2) {
            nmbVar.d = true;
            eeVar.V = on6.M0(2131754116, null);
        } else {
            nmbVar.d = false;
            eeVar.V = on6.M0(2131754111, null);
        }
        nmbVar.c = new ArrayList(arrayList);
        nmbVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        nmbVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        m7c.X(textView, j6c.A6, null);
        textView.setGravity(zdf.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cm.M(23.0f), cm.M(10.0f), cm.M(23.0f), 0);
        if (stickerSetCovered.set.masks) {
            textView.setText(on6.M0(2131754117, null));
        } else {
            textView.setText(on6.M0(2131754112, null));
        }
        linearLayout.addView(textView, zdf.o(-2, -2));
        bn9 bn9Var = new bn9(parentActivity, null);
        eeVar.getContext();
        bn9Var.setLayoutManager(new ug6(1, false));
        bn9Var.setAdapter(new mmb(nmbVar, parentActivity));
        bn9Var.setVerticalScrollBarEnabled(false);
        bn9Var.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        bn9Var.setGlowColor(-657673);
        linearLayout.addView(bn9Var, zdf.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        nmbVar.g(on6.M0(2131752000, null), new ffa((byte) 24));
        if (eVar2 != null) {
            nmbVar.j(on6.M0(2131745093, null), new uva(nmbVar, (byte) 18));
        }
        eVar.showDialog(eeVar);
    }

    public final void E() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (this.q0 || System.currentTimeMillis() - getUserConfig().k0 < 86400000) {
            return;
        }
        this.q0 = true;
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetTonGifts();
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new h17(this, (byte) 9));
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
    public final void E0(ArrayList arrayList, boolean z) {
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
            if (hwa.p == null) {
                hwa.p = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", hwa.p).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            if (z) {
                s1b.o(a.b);
            } else {
                List f = s1b.f(a.b);
                if (f != null && !f.isEmpty()) {
                    arrayList4.add("compose");
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        arrayList4.add("did3_" + ug7.C1(((TLRPC.TL_topPeer) arrayList2.get(i5)).peer));
                    }
                    for (int i6 = 0; i6 < f.size(); i6++) {
                        String str3 = ((n1b) f.get(i6)).b;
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
                    s1b.p(a.b, arrayList5);
                }
            }
            Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            n1b n1bVar = new n1b();
            n1bVar.a = context;
            n1bVar.b = "compose";
            String str4 = 0;
            n1bVar.e = on6.M0(2131747950, null);
            n1bVar.f = on6.M0(2131747950, null);
            n1bVar.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            n1bVar.m = 0;
            n1bVar.c = new Intent[]{intent};
            if (TextUtils.isEmpty(n1bVar.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = n1bVar.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                s1b.n(a.b, n1bVar);
            } else {
                arrayList6.add(n1bVar);
                if (arrayList3.contains("compose")) {
                    s1b.A(a.b, arrayList6);
                } else {
                    s1b.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet = new HashSet(1);
            hashSet.add(b2);
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                Intent intent2 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long C1 = ug7.C1(((TLRPC.TL_topPeer) arrayList2.get(i7)).peer);
                if (gl3.D(C1)) {
                    intent2.putExtra("userId", C1);
                    user = getMessagesController().X1(Long.valueOf(C1));
                    i = i7;
                    chat = str4;
                } else {
                    i = i7;
                    long j = -C1;
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                    intent2.putExtra("chatId", j);
                    chat = M0;
                    user = str4;
                }
                if ((user == null || muc.z(user)) && chat == null) {
                    i3 = i4;
                    bitmap = str4;
                } else if (user != null) {
                    str = gz2.m(i4, user.first_name, user.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                    if (userProfilePhoto != null) {
                        fileLocation = userProfilePhoto.photo_small;
                        int i8 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + C1);
                        intent2.putExtra("dialogId", C1);
                        intent2.putExtra("hash", hwa.p);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                getFileLoader().getClass();
                                bitmap2 = BitmapFactory.decodeFile(kj4.L(fileLocation, str4, true, true).toString());
                                if (bitmap2 != null) {
                                    try {
                                        int M = cm.M(48.0f);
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
                                                    path.addCircle(M / 2, M / 2, (M / 2) - cm.M(2.0f), Path.Direction.CW);
                                                    h2.toggleInverseFillType();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = null;
                                                    pj4.g(th, true);
                                                    String str5 = "did3_" + C1;
                                                    if (TextUtils.isEmpty(str2)) {
                                                    }
                                                    Context context2 = a.b;
                                                    n1b n1bVar2 = new n1b();
                                                    n1bVar2.a = context2;
                                                    n1bVar2.b = str5;
                                                    n1bVar2.e = r1;
                                                    n1bVar2.f = r1;
                                                    n1bVar2.m = i + 1;
                                                    Intent[] intentArr2 = new Intent[1];
                                                    intentArr2[i8] = intent2;
                                                    n1bVar2.c = intentArr2;
                                                    if (hwa.t0) {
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
                                                pj4.g(th, true);
                                                String str52 = "did3_" + C1;
                                                if (TextUtils.isEmpty(str2)) {
                                                }
                                                Context context22 = a.b;
                                                n1b n1bVar22 = new n1b();
                                                n1bVar22.a = context22;
                                                n1bVar22.b = str52;
                                                n1bVar22.e = r1;
                                                n1bVar22.f = r1;
                                                n1bVar22.m = i + 1;
                                                Intent[] intentArr22 = new Intent[1];
                                                intentArr22[i8] = intent2;
                                                n1bVar22.c = intentArr22;
                                                if (hwa.t0) {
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
                                        g2.set(cm.M(2.0f), cm.M(2.0f), cm.M(46.0f), cm.M(46.0f));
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
                                        pj4.g(th, true);
                                        String str522 = "did3_" + C1;
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        Context context222 = a.b;
                                        n1b n1bVar222 = new n1b();
                                        n1bVar222.a = context222;
                                        n1bVar222.b = str522;
                                        n1bVar222.e = r1;
                                        n1bVar222.f = r1;
                                        n1bVar222.m = i + 1;
                                        Intent[] intentArr222 = new Intent[1];
                                        intentArr222[i8] = intent2;
                                        n1bVar222.c = intentArr222;
                                        if (hwa.t0) {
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
                        String str5222 = "did3_" + C1;
                        String str6 = TextUtils.isEmpty(str2) ? " " : str2;
                        Context context2222 = a.b;
                        n1b n1bVar2222 = new n1b();
                        n1bVar2222.a = context2222;
                        n1bVar2222.b = str5222;
                        n1bVar2222.e = str6;
                        n1bVar2222.f = str6;
                        n1bVar2222.m = i + 1;
                        Intent[] intentArr2222 = new Intent[1];
                        intentArr2222[i8] = intent2;
                        n1bVar2222.c = intentArr2222;
                        if (hwa.t0) {
                            i3 = i8;
                            tt ttVar = new tt(i3);
                            ttVar.addAll(hashSet);
                            n1bVar2222.j = ttVar;
                        } else {
                            i3 = i8;
                        }
                        if (bitmap2 != null) {
                            n1bVar2222.h = IconCompat.c(bitmap2);
                        } else {
                            n1bVar2222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(n1bVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = n1bVar2222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            s1b.n(context3, n1bVar2222);
                        } else {
                            if (TextUtils.isEmpty(n1bVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr4 = n1bVar2222.c;
                            if (intentArr4 == null || intentArr4.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(n1bVar2222);
                            if (arrayList3.contains(str5222)) {
                                s1b.A(a.b, arrayList6);
                            } else {
                                s1b.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = str4;
                    int i82 = i4;
                    intent2.putExtra("currentAccount", this.currentAccount);
                    intent2.setAction("com.tmessages.openchat" + C1);
                    intent2.putExtra("dialogId", C1);
                    intent2.putExtra("hash", hwa.p);
                    intent2.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str52222 = "did3_" + C1;
                    if (TextUtils.isEmpty(str2)) {
                    }
                    Context context22222 = a.b;
                    n1b n1bVar22222 = new n1b();
                    n1bVar22222.a = context22222;
                    n1bVar22222.b = str52222;
                    n1bVar22222.e = str6;
                    n1bVar22222.f = str6;
                    n1bVar22222.m = i + 1;
                    Intent[] intentArr22222 = new Intent[1];
                    intentArr22222[i82] = intent2;
                    n1bVar22222.c = intentArr22222;
                    if (hwa.t0) {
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
                        intent2.setAction("com.tmessages.openchat" + C1);
                        intent2.putExtra("dialogId", C1);
                        intent2.putExtra("hash", hwa.p);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str522222 = "did3_" + C1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context222222 = a.b;
                        n1b n1bVar222222 = new n1b();
                        n1bVar222222.a = context222222;
                        n1bVar222222.b = str522222;
                        n1bVar222222.e = str6;
                        n1bVar222222.f = str6;
                        n1bVar222222.m = i + 1;
                        Intent[] intentArr222222 = new Intent[1];
                        intentArr222222[i822] = intent2;
                        n1bVar222222.c = intentArr222222;
                        if (hwa.t0) {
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
                        intent2.setAction("com.tmessages.openchat" + C1);
                        intent2.putExtra("dialogId", C1);
                        intent2.putExtra("hash", hwa.p);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str5222222 = "did3_" + C1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context2222222 = a.b;
                        n1b n1bVar2222222 = new n1b();
                        n1bVar2222222.a = context2222222;
                        n1bVar2222222.b = str5222222;
                        n1bVar2222222.e = str6;
                        n1bVar2222222.f = str6;
                        n1bVar2222222.m = i + 1;
                        Intent[] intentArr2222222 = new Intent[1];
                        intentArr2222222[i8222] = intent2;
                        n1bVar2222222.c = intentArr2222222;
                        if (hwa.t0) {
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

    public final void E1(long j, long j3, g47 g47Var) {
        SharedPreferences l = fr1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (g47Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, g47Var.toString()).apply();
            this.U1.k(hash, g47Var);
        }
    }

    public final void F(long j, long j3, boolean z) {
        cu6 cu6Var = this.x1;
        cu6 cu6Var2 = (cu6) cu6Var.f(j);
        TLRPC.DraftMessage draftMessage = cu6Var2 != null ? (TLRPC.DraftMessage) cu6Var2.f(j3) : null;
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
                U1(j, j3, draftMessage.message, draftMessage.entities, null, null, null, 0L, draftMessage.no_webpage, true, null);
                return;
            }
            cu6 cu6Var3 = (cu6) cu6Var.f(j);
            if (cu6Var3 != null) {
                cu6Var3.l(j3);
                if (cu6Var3.m() == 0) {
                    cu6Var.l(j);
                }
            }
            cu6 cu6Var4 = this.y1;
            cu6 cu6Var5 = (cu6) cu6Var4.f(j);
            if (cu6Var5 != null) {
                cu6Var5.l(j3);
                if (cu6Var5.m() == 0) {
                    cu6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().i5(null);
                getNotificationCenter().k(v18.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = wz8.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = wz8.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void F0(int i, boolean z) {
        if (!z) {
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            tL_messages_getArchivedStickers.limit = 0;
            tL_messages_getArchivedStickers.masks = i == 1;
            tL_messages_getArchivedStickers.emojis = i == 5;
            getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new q42(this, i, (byte) 2));
            return;
        }
        int i3 = ep7.s1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            F0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(v18.b1, Integer.valueOf(i));
        }
    }

    public final void F1(TLRPC.TL_emojiStatus tL_emojiStatus) {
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
                nk4.v(1, arrayListArr[0]);
            }
            TL_account.TL_emojiStatuses tL_emojiStatuses = new TL_account.TL_emojiStatuses();
            tL_emojiStatuses.hash = this.H0[0];
            tL_emojiStatuses.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new fj4((Object) this, i, (Object) tL_emojiStatuses, (byte) 7));
        }
    }

    public final void G(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().i5(null);
            getNotificationCenter().k(v18.r, new Object[0]);
        }
    }

    public final void G0() {
        H0(false, true, null);
    }

    public final void G1(long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle) {
        k();
        if (A0(inputaicomposestyle)) {
            inputaicomposestyle = null;
        }
        cu6 cu6Var = this.u1;
        if (j((TL_aicompose.inputAiComposeStyle) cu6Var.f(j), inputaicomposestyle)) {
            return;
        }
        SharedPreferences.Editor edit = k().edit();
        if (inputaicomposestyle == null) {
            cu6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            cu6Var.k(j, inputaicomposestyle);
            try {
                SerializedData serializedData = new SerializedData(inputaicomposestyle.getObjectSize());
                inputaicomposestyle.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(v18.Z5, Long.valueOf(j));
    }

    public final void H() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(v18.U0, new Object[0]);
        getNotificationCenter().k(v18.V0, new Object[0]);
        getNotificationCenter().k(v18.W0, new Object[0]);
        getNotificationCenter().k(v18.X0, new Object[0]);
        getMessagesStorage().a.b(new k17(this, (byte) 17));
        o();
    }

    public final void H0(boolean z, boolean z2, q65 q65Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new k17(this, (byte) 16));
            return;
        }
        TLRPC.TL_messages_getAttachMenuBots tL_messages_getAttachMenuBots = new TLRPC.TL_messages_getAttachMenuBots();
        tL_messages_getAttachMenuBots.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(tL_messages_getAttachMenuBots, new i24(this, q65Var, (byte) 27));
    }

    public final void H1(long j, TL_bots.BotInfo botInfo) {
        if (botInfo == null) {
            return;
        }
        this.B1.put(botInfo.user_id + "_" + j, botInfo);
        getMessagesStorage().a.b(new xn6((Object) this, (Object) botInfo, j, (byte) 1));
    }

    public final boolean I(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (gl3.n(((TLRPC.TL_topPeer) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(boolean z) {
        String string;
        long j;
        TLRPC.TL_emojiList tL_emojiList;
        Throwable th;
        SharedPreferences l = fr1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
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
                    pj4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 == null) {
                    }
                    TL_account.getDefaultProfilePhotoEmojis getdefaultprofilephotoemojis = new TL_account.getDefaultProfilePhotoEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    getConnectionsManager().sendRequest(getdefaultprofilephotoemojis, new el1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                tL_emojiList = null;
                th = th3;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = g31.a;
            return;
        }
        TL_account.getDefaultProfilePhotoEmojis getdefaultprofilephotoemojis2 = new TL_account.getDefaultProfilePhotoEmojis();
        if (tL_emojiList2 != null) {
            getdefaultprofilephotoemojis2.hash = tL_emojiList2.hash;
        }
        getConnectionsManager().sendRequest(getdefaultprofilephotoemojis2, new el1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void I1(rr7 rr7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        if (rr7Var != null) {
            try {
                if (rr7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + rr7Var.a + " AND tid = " + rr7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + rr7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < message.id || ug7.k3(intValue) || ug7.k3(message.id)) {
                    SQLitePreparedStatement executeFast = rr7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    ug7.x5(message);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                    message.serializeToStream(nativeByteBuffer);
                    long j = rr7Var.b;
                    long j3 = rr7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, rr7Var.b);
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
                    cm.f3(new y17(this, rr7Var, message));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final Intent J(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!gl3.D(j)) {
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

    public final void J0(long j, long j3, boolean z, int i, gl7 gl7Var) {
        if (z) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(j + "_" + j3);
            if (botInfo != null) {
                getNotificationCenter().k(v18.F0, botInfo, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new pf2(this, j, j3, gl7Var, i, (byte) 1));
    }

    public final void J1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new uf6((Object) this, (Object) tL_messages_stickerSet, (Object) str, i, (byte) 3));
    }

    public final Intent K(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (gl3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().a1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (gl3.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!gl3.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final TL_bots.BotInfo K0(long j, long j3) {
        TL_bots.BotInfo botInfo;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = wz8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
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

    public final void K1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: p27
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                l47 l47Var = l47.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = l47Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = l47Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    pj4.g(e, true);
                }
            }
        });
    }

    public final void L0(rr7 rr7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(rr7Var);
        byte b = 0;
        if (message != null) {
            getNotificationCenter().k(v18.I0, message, rr7Var);
        } else {
            getMessagesStorage().a.b(new w37(this, rr7Var, z, b));
        }
    }

    public final void L1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new jc5(this, j3, j, i, i3, (byte) 1));
    }

    public final void M0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new TLRPC.TL_messages_getAllDrafts(), new h17(this, (byte) 1));
    }

    public final void M1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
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
        cu6 cu6Var = this.Q;
        if (cu6Var.d(j)) {
            cu6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
        }
        Y1(tL_messages_stickerSet);
        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
        int i4 = stickerSet3.masks ? 1 : stickerSet3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(v18.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(int i, boolean z) {
        TL_account.getChannelDefaultEmojiStatuses getchanneldefaultemojistatuses;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new jy1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            TL_account.getRecentEmojiStatuses getrecentemojistatuses = new TL_account.getRecentEmojiStatuses();
            getrecentemojistatuses.hash = jArr[i];
            getchanneldefaultemojistatuses = getrecentemojistatuses;
        } else if (i == 1) {
            TL_account.getDefaultEmojiStatuses getdefaultemojistatuses = new TL_account.getDefaultEmojiStatuses();
            getdefaultemojistatuses.hash = jArr[i];
            getchanneldefaultemojistatuses = getdefaultemojistatuses;
        } else {
            TL_account.getChannelDefaultEmojiStatuses getchanneldefaultemojistatuses2 = new TL_account.getChannelDefaultEmojiStatuses();
            getchanneldefaultemojistatuses2.hash = jArr[i];
            getchanneldefaultemojistatuses = getchanneldefaultemojistatuses2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(getchanneldefaultemojistatuses, new k37(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(boolean z, boolean z2) {
        long j;
        TLRPC.TL_messages_getFeaturedStickers tL_messages_getFeaturedStickers;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        byte b = 1;
        zArr[z ? 1 : 0] = true;
        if (z2) {
            getMessagesStorage().a.b(new l37(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            TLRPC.TL_messages_getFeaturedEmojiStickers tL_messages_getFeaturedEmojiStickers = new TLRPC.TL_messages_getFeaturedEmojiStickers();
            j = jArr[1];
            tL_messages_getFeaturedEmojiStickers.hash = j;
            tL_messages_getFeaturedStickers = tL_messages_getFeaturedEmojiStickers;
        } else {
            TLRPC.TL_messages_getFeaturedStickers tL_messages_getFeaturedStickers2 = new TLRPC.TL_messages_getFeaturedStickers();
            j = jArr[0];
            tL_messages_getFeaturedStickers2.hash = j;
            tL_messages_getFeaturedStickers = tL_messages_getFeaturedStickers2;
        }
        getConnectionsManager().sendRequest(tL_messages_getFeaturedStickers, new c47(this, z, j, (byte) 0));
    }

    public final void N1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new w80(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
    }

    public final void O(String[] strArr, boolean z) {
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
                getMessagesStorage().a.b(new b27(this, str, b));
            }
        }
    }

    public final void O0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new ps6((Object) this, (Object) stickerSet, (byte) 20));
            return;
        }
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_messages_getStickerSet.stickerset = tL_inputStickerSetID;
        tL_inputStickerSetID.id = stickerSet.id;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new h17(this, (byte) 7));
    }

    public final void P(TLRPC.InputStickerSet inputStickerSet, rvc rvcVar) {
        String y0 = y0(inputStickerSet);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(y0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(y0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(rvcVar);
            return;
        }
        arrayList.add(rvcVar);
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = inputStickerSet;
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new c27(this, y0, (byte) 1));
    }

    public final void P0(boolean z) {
        if (this.r1 || !getUserConfig().Z) {
            return;
        }
        if (z) {
            if (this.q1) {
                return;
            }
            this.r1 = true;
            getMessagesStorage().a.b(new k17(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        TLRPC.TL_contacts_getTopPeers tL_contacts_getTopPeers = new TLRPC.TL_contacts_getTopPeers();
        tL_contacts_getTopPeers.hash = 0L;
        tL_contacts_getTopPeers.bots_pm = false;
        tL_contacts_getTopPeers.correspondents = true;
        tL_contacts_getTopPeers.groups = false;
        tL_contacts_getTopPeers.channels = false;
        tL_contacts_getTopPeers.bots_inline = true;
        tL_contacts_getTopPeers.bots_guestchat = true;
        tL_contacts_getTopPeers.bots_app = true;
        tL_contacts_getTopPeers.offset = 0;
        tL_contacts_getTopPeers.limit = 20;
        getConnectionsManager().sendRequestTyped(tL_contacts_getTopPeers, new tc((byte) 0), new k25((Object) this, (byte) 17));
    }

    public final void P1(long j) {
        ArrayList arrayList = this.n1;
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_topPeer) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsInline();
                tL_contacts_resetTopPeerRating.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new hi2(b));
                getMessagesStorage().a.b(new f37(this, j, 1));
                getNotificationCenter().k(v18.V0, new Object[0]);
                return;
            }
        }
    }

    public final void Q(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {t0(5)};
        e37 e37Var = new e37(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            e37Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        cm.f3(new yf5(this, zArr, arrayListArr, e37Var, (byte) 28));
        cm.g3(new ps6((Object) zArr, (Object) e37Var, (byte) 19), 900L);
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
    public final void Q0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, vk9 vk9Var, String str) {
        final boolean z;
        TLRPC.TL_messages_search tL_messages_search;
        if (gl3.y(j)) {
            if (dg2.S(this.currentAccount, -j)) {
                z = true;
                if (g31.a) {
                    pj4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || gl3.B(j)) {
                    f47 f47Var = new f47(this, i, j, i4, j3, i5, vk9Var, i3, i7, i6, z, i8);
                    sr7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(f47Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(f47Var);
                    return;
                }
                tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.limit = i;
                if (i4 == 0) {
                    tL_messages_search.offset_id = i4;
                    tL_messages_search.add_offset = -i;
                } else {
                    tL_messages_search.offset_id = i3;
                }
                if (vk9Var != null) {
                    tL_messages_search.flags |= 8;
                    tL_messages_search.saved_reaction.add(vk9Var.g());
                }
                if (i5 != 0) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                } else if (i5 == 6) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (i5 == 7) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else if (i5 == 1) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (i5 == 2) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                } else if (i5 == 3) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (i5 == 4) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                } else if (i5 == 5) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterGif();
                } else if (i5 == 8) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPoll();
                }
                if (TextUtils.isEmpty(str)) {
                    tL_messages_search.q = str;
                } else {
                    tL_messages_search.q = "";
                }
                tL_messages_search.peer = getMessagesController().j1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        tL_messages_search.saved_peer_id = getMessagesController().j1(j3);
                        tL_messages_search.flags |= 4;
                    } else {
                        tL_messages_search.top_msg_id = (int) j3;
                        tL_messages_search.flags |= 2;
                    }
                }
                if (tL_messages_search.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: v37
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
                            l47 l47Var = l47.this;
                            ep7 messagesController = l47Var.getMessagesController();
                            ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                            long j4 = this.b;
                            messagesController.q4(arrayList2, j4);
                            ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            l47Var.w1(messages_messages, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (g31.a) {
        }
        if (i6 == 0) {
        }
        tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i;
        if (i4 == 0) {
        }
        if (vk9Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        tL_messages_search.peer = getMessagesController().j1(j);
        if (j3 != 0) {
        }
        if (tL_messages_search.peer != null) {
        }
    }

    public final void Q1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((ug7) arrayList.get(i4)).f1()) {
                this.g1.add((ug7) arrayList.remove(i4));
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
            if (i == ((ug7) arrayList2.get(i5)).f1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((ug7) this.e1.get(i3)).f1()) {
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
    public final ArrayList R() {
        boolean z = this.K0[1];
        ArrayList[] arrayListArr = this.I0;
        if (z) {
            if (arrayListArr[1] != null) {
                Long[] lArr = this.J0;
                if (lArr[1] != null) {
                }
            }
            N(1, false);
        } else {
            N(1, true);
        }
        return arrayListArr[1];
    }

    public final void R0() {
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
        a2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
        this.i1 = i;
    }

    public final void R1(long j) {
        byte b = 0;
        for (int i = 0; i < this.m1.size(); i++) {
            if (((TLRPC.TL_topPeer) this.m1.get(i)).peer.user_id == j) {
                this.m1.remove(i);
                getNotificationCenter().k(v18.U0, new Object[0]);
                TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryCorrespondents();
                tL_contacts_resetTopPeerRating.peer = getMessagesController().j1(j);
                getMessagesStorage().a.b(new f37(this, j, b));
                getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new hi2(b));
                return;
            }
        }
    }

    public final String S() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = ep7.s1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
        }
        this.s = string;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v9, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r6v10, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r6v3, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r7v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    public final ArrayList S0(long j, long j3, ArrayList arrayList, boolean z) {
        Object join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList<Integer> arrayList4 = new ArrayList<>(arrayList);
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
                        sr7.d(TLdeserialize, arrayList8, arrayList9, null);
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
                            sr7.d(TLdeserialize2, arrayList8, arrayList9, null);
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
                TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                tL_channels_getMessages.channel = getMessagesController().h1(j3);
                tL_channels_getMessages.id = arrayList4;
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(tL_channels_getMessages, new q17(this, j3, j, tL_channels_getMessages));
            } else {
                arrayList2 = arrayList9;
                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                tL_messages_getMessages.id = arrayList4;
                getConnectionsManager().sendRequest(tL_messages_getMessages, new vk7((Object) this, j, (Object) tL_messages_getMessages, (byte) 4));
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
                return m(arrayList5, arrayList6, arrayList3, true, true);
            }
            m(arrayList5, arrayList6, arrayList3, true, false);
            return null;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public final void S1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new s15(arrayList, (byte) 1));
        this.b0[i] = s(arrayListArr[i]);
        getNotificationCenter().k(v18.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final TLRPC.DraftMessage T(long j, long j3) {
        cu6 cu6Var = (cu6) this.x1.f(j);
        if (cu6Var == null) {
            return null;
        }
        return (TLRPC.DraftMessage) cu6Var.f(j3);
    }

    public final void T0(final int i, final int i3, final long j) {
        cu6 cu6Var = this.t1;
        if (cu6Var.h(j) >= 0) {
            return;
        }
        cu6Var.k(j, Boolean.TRUE);
        final TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.peer = getMessagesController().j1(j);
        tL_messages_search.limit = 40;
        tL_messages_search.offset_id = i;
        tL_messages_search.q = "";
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPinned();
        getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: o37
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                cu6 cu6Var2;
                l47 l47Var = l47.this;
                l47Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof TLRPC.messages_Messages;
                int i5 = i3;
                if (z2) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cu6 cu6Var3 = new cu6();
                    for (int i6 = 0; i6 < messages_messages.users.size(); i6++) {
                        TLRPC.User user = messages_messages.users.get(i6);
                        cu6Var3.k(user.id, user);
                    }
                    cu6 cu6Var4 = new cu6();
                    for (int i7 = 0; i7 < messages_messages.chats.size(); i7++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i7);
                        cu6Var4.k(chat.id, chat);
                    }
                    l47Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                    l47Var.getMessagesController().k4(messages_messages.users, false);
                    l47Var.getMessagesController().d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Message message = messages_messages.messages.get(i8);
                        if ((message instanceof TLRPC.TL_messageService) || (message instanceof TLRPC.TL_messageEmpty)) {
                            cu6Var2 = cu6Var4;
                        } else {
                            arrayList.add(Integer.valueOf(message.id));
                            cu6Var2 = cu6Var4;
                            hashMap.put(Integer.valueOf(message.id), new ug7(l47Var.currentAccount, message, cu6Var3, cu6Var2, false, false));
                        }
                        i8++;
                        cu6Var4 = cu6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = messages_messages.messages.size() >= tL_messages_search.limit ? 0 : 1;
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
                sr7 messagesStorage = l47Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.i2(j3, arrayList, true, i4, i, z, hashMap);
                cm.f3(new l27(l47Var, j3, (byte) 3));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        boolean z;
        boolean z2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.M.f(tL_messages_stickerSet.set.id);
        String str = (String) this.V.f(tL_messages_stickerSet.set.id);
        if (str != null) {
            this.U.put(str, tL_messages_stickerSet);
            J1(str, tL_messages_stickerSet, (int) (System.currentTimeMillis() / 1000));
        }
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.R.get(tL_messages_stickerSet.set.short_name);
        }
        byte b = 1;
        if (tL_messages_stickerSet2 == null) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.Q.f(tL_messages_stickerSet.set.id);
            if (tL_messages_stickerSet2 != null) {
                z = true;
                if (tL_messages_stickerSet2 == null) {
                    if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                        tL_messages_stickerSet2.documents = tL_messages_stickerSet.documents;
                        tL_messages_stickerSet2.packs = tL_messages_stickerSet.packs;
                        tL_messages_stickerSet2.set = tL_messages_stickerSet.set;
                        cm.f3(new o17(this, tL_messages_stickerSet, b));
                        z2 = true;
                    } else {
                        cu6 cu6Var = new cu6();
                        int size = tL_messages_stickerSet.documents.size();
                        for (int i = 0; i < size; i++) {
                            TLRPC.Document document = tL_messages_stickerSet.documents.get(i);
                            cu6Var.k(document.id, document);
                        }
                        int size2 = tL_messages_stickerSet2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            TLRPC.Document document2 = (TLRPC.Document) cu6Var.f(tL_messages_stickerSet2.documents.get(i3).id);
                            if (document2 != null) {
                                tL_messages_stickerSet2.documents.set(i3, document2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new o17(this, tL_messages_stickerSet2, (byte) 2));
                            return;
                        }
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        int i4 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                        ArrayList[] arrayListArr = this.K;
                        ArrayList arrayList = arrayListArr[i4];
                        int[] iArr = this.c0;
                        int i5 = iArr[i4];
                        long[] jArr = this.b0;
                        N1(i4, i5, jArr[i4], arrayList);
                        if ("AnimatedEmojies".equals(tL_messages_stickerSet.set.short_name)) {
                            N1(4, iArr[4], jArr[4], arrayListArr[4]);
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

    public final g47 U(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                g47 g47Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                g47 g47Var2 = new g47();
                                g47Var2.a = split[0];
                                g47Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    g47Var2.c = Integer.parseInt(split2[0]) != 0;
                                    g47Var2.d = Float.parseFloat(split2[1]);
                                    g47Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    g47Var2.c = Integer.parseInt(split[4]) != 0;
                                    g47Var2.d = 0.0f;
                                    g47Var2.e = 1.0f;
                                }
                                g47Var = g47Var2;
                            }
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                if (g47Var != null) {
                    this.U1.k(Long.parseLong(key), g47Var);
                }
            }
            this.T1 = true;
        }
        return (g47) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void U0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new k17(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new TLRPC.TL_help_getPremiumPromo(), new h17(this, (byte) 8));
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
    
        if ((r13 == r14 ? true : (r13 == null || r14 == null) ? false : android.text.TextUtils.equals(h1a.h(r13, null), h1a.h(r14, null))) != false) goto L96;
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
    public final void U1(long j, long j3, CharSequence charSequence, ArrayList arrayList, TLRPC.Message message, ow1 ow1Var, TLRPC.SuggestedPost suggestedPost, long j4, boolean z, boolean z2, TL_iv.RichMessage richMessage) {
        TLRPC.Message message2;
        int i;
        TLRPC.InputReplyTo inputReplyTo;
        boolean equals;
        TLRPC.Message message3 = (getMessagesController().v2(j) && j3 == 0) ? null : message;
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
            if (ow1Var != null) {
                boolean z3 = ow1Var.m;
                if (z3) {
                    ArrayList arrayList2 = ow1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        tL_draftMessageEmpty.reply_to.quote_rich = new ArrayList<>(ow1Var.n);
                        TLRPC.InputReplyTo inputReplyTo2 = tL_draftMessageEmpty.reply_to;
                        inputReplyTo2.flags |= 16;
                        inputReplyTo2.quote_offset = z3 ? ow1Var.o : ow1Var.b;
                    }
                } else {
                    String str = ow1Var.i;
                    tL_inputReplyToMessage.quote_text = str;
                    if (str != null) {
                        tL_inputReplyToMessage.flags |= 20;
                        tL_inputReplyToMessage.quote_offset = ow1Var.b;
                    }
                    ArrayList<TLRPC.MessageEntity> arrayList3 = ow1Var.j;
                    tL_inputReplyToMessage.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        tL_draftMessageEmpty.reply_to.quote_entities = new ArrayList<>(tL_draftMessageEmpty.reply_to.quote_entities);
                        tL_draftMessageEmpty.reply_to.flags |= 8;
                    }
                }
                ug7 ug7Var = ow1Var.a;
                if (ug7Var != null && ug7Var.k != null) {
                    TLRPC.Peer y1 = getMessagesController().y1(j);
                    TLRPC.Peer peer = ow1Var.a.k.peer_id;
                    if (!ug7.C5(y1, peer)) {
                        TLRPC.InputReplyTo inputReplyTo3 = tL_draftMessageEmpty.reply_to;
                        inputReplyTo3.flags |= 2;
                        inputReplyTo3.reply_to_peer_id = getMessagesController().m1(peer);
                    }
                }
            } else if (j != ug7.B0(message3)) {
                TLRPC.InputReplyTo inputReplyTo4 = tL_draftMessageEmpty.reply_to;
                inputReplyTo4.flags |= 2;
                inputReplyTo4.reply_to_peer_id = getMessagesController().m1(getMessagesController().y1(ug7.B0(message3)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_draftMessageEmpty.entities = arrayList;
            tL_draftMessageEmpty.flags |= 8;
        }
        TLRPC.Chat M0 = ep7.s1(this.currentAccount).M0(Long.valueOf(-j));
        if (dg2.p0(M0) && dg2.A(this.currentAccount, M0, 24)) {
            tL_draftMessageEmpty.flags |= 16;
            TLRPC.InputReplyTo inputReplyTo5 = tL_draftMessageEmpty.reply_to;
            if (inputReplyTo5 == null) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_draftMessageEmpty.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = getMessagesController().j1(j3);
            } else {
                inputReplyTo5.monoforum_peer_id = getMessagesController().j1(j3);
                tL_draftMessageEmpty.reply_to.flags |= 32;
            }
        }
        if (suggestedPost != null) {
            tL_draftMessageEmpty.suggested_post = suggestedPost;
        }
        cu6 cu6Var = (cu6) this.x1.f(j);
        TLRPC.DraftMessage draftMessage = cu6Var == null ? null : (TLRPC.DraftMessage) cu6Var.f(j3);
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
                            if (ug7.B5(inputReplyTo6.reply_to_peer_id, inputReplyTo7.reply_to_peer_id) && TextUtils.equals(inputReplyTo6.quote_text, inputReplyTo7.quote_text)) {
                                ArrayList<TL_iv.RichText> arrayList4 = inputReplyTo6.quote_rich;
                                if (arrayList4 != null || inputReplyTo7.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList5 = inputReplyTo7.quote_rich;
                                }
                            }
                        } else if (inputReplyTo6 instanceof TLRPC.TL_inputReplyToStory) {
                            if (ug7.B5(inputReplyTo6.peer, inputReplyTo7.peer)) {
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
                    jk m = jk.m(starsAmount);
                    jk m2 = jk.m(starsAmount2);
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
                            pj4.g(e, true);
                        }
                    }
                    equals = false;
                }
                if (equals && draftMessage.no_webpage == tL_draftMessageEmpty.no_webpage && draftMessage.effect == tL_draftMessageEmpty.effect) {
                    return;
                }
            }
            V1(j, j3, tL_draftMessageEmpty, message2, false);
            if (j3 != 0 || dg2.c0(M0) || dg2.p0(M0)) {
                if (gl3.B(j)) {
                    TLRPC.TL_messages_saveDraft tL_messages_saveDraft = new TLRPC.TL_messages_saveDraft();
                    tL_messages_saveDraft.peer = getMessagesController().j1(j);
                    tL_messages_saveDraft.message = tL_draftMessageEmpty.message;
                    tL_messages_saveDraft.no_webpage = tL_draftMessageEmpty.no_webpage;
                    tL_messages_saveDraft.reply_to = tL_draftMessageEmpty.reply_to;
                    tL_messages_saveDraft.suggested_post = tL_draftMessageEmpty.suggested_post;
                    tL_messages_saveDraft.entities = tL_draftMessageEmpty.entities;
                    TL_iv.RichMessage richMessage4 = tL_draftMessageEmpty.rich_message;
                    if (richMessage4 != null) {
                        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
                        tL_inputRichMessage.rtl = richMessage4.rtl;
                        tL_inputRichMessage.blocks = new ArrayList<>(richMessage4.blocks.size());
                        for (int i3 = 0; i3 < richMessage4.blocks.size(); i3++) {
                            tL_inputRichMessage.blocks.add(noa.x0(richMessage4.blocks.get(i3)));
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
                        tL_messages_saveDraft.rich_message = tL_inputRichMessage;
                    }
                    if ((tL_draftMessageEmpty.flags & 128) != 0) {
                        tL_messages_saveDraft.effect = tL_draftMessageEmpty.effect;
                        tL_messages_saveDraft.flags |= 128;
                    }
                    i = 0;
                    getConnectionsManager().sendRequest(tL_messages_saveDraft, new hi2(0 == true ? 1 : 0));
                } else {
                    i = 0;
                }
                getMessagesController().i5(null);
                getNotificationCenter().k(v18.r, new Object[i]);
            }
            return;
        }
        message2 = message3;
        V1(j, j3, tL_draftMessageEmpty, message2, false);
        if (j3 != 0) {
        }
        if (gl3.B(j)) {
        }
        getMessagesController().i5(null);
        getNotificationCenter().k(v18.r, new Object[i]);
    }

    public final TLRPC.Document V(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList t0 = t0(4);
        int size = t0.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i);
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

    public final void V0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new k17(this, (byte) 15));
            return;
        }
        TLRPC.TL_messages_getAvailableReactions tL_messages_getAvailableReactions = new TLRPC.TL_messages_getAvailableReactions();
        tL_messages_getAvailableReactions.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(tL_messages_getAvailableReactions, new h17(this, (byte) 4));
    }

    public final void V1(final long j, final long j3, TLRPC.DraftMessage draftMessage, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        TLRPC.InputReplyTo inputReplyTo;
        TLRPC.Chat M0;
        String str2;
        if (getMessagesController().v2(j) && j3 == 0 && TextUtils.isEmpty(draftMessage.message)) {
            TLRPC.InputReplyTo inputReplyTo2 = draftMessage.reply_to;
            if (inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage) {
                ((TLRPC.TL_inputReplyToMessage) inputReplyTo2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        ep7 messagesController = getMessagesController();
        cu6 cu6Var = this.x1;
        cu6 cu6Var2 = this.y1;
        if (draftMessage == null || (draftMessage instanceof TLRPC.TL_draftMessageEmpty)) {
            cu6 cu6Var3 = (cu6) cu6Var.f(j);
            if (cu6Var3 != null) {
                cu6Var3.l(j3);
                if (cu6Var3.m() == 0) {
                    cu6Var.l(j);
                }
            }
            cu6 cu6Var4 = (cu6) cu6Var2.f(j);
            if (cu6Var4 != null) {
                cu6Var4.l(j3);
                if (cu6Var4.m() == 0) {
                    cu6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = wz8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = wz8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            cu6 cu6Var5 = messagesController.W;
            TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var5.f(j);
            if (dialog != null && dialog.top_message == 0) {
                cu6Var5.l(dialog.id);
                messagesController.y.remove(dialog);
            }
        } else {
            cu6 cu6Var6 = (cu6) cu6Var.f(j);
            if (cu6Var6 == null) {
                cu6Var6 = new cu6();
                cu6Var.k(j, cu6Var6);
            }
            cu6Var6.k(j3, draftMessage);
            if (j3 == 0) {
                messagesController.f4(j, draftMessage);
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
                pj4.g(e, true);
            }
        }
        cu6 cu6Var7 = (cu6) cu6Var2.f(j);
        TLRPC.User user = null;
        if (message != null || draftMessage == null || draftMessage.reply_to == null) {
            if (draftMessage != null && draftMessage.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        } else {
            if (cu6Var7 != null) {
                message2 = (TLRPC.Message) cu6Var7.f(j3);
            }
            message2 = message;
        }
        if (message2 == null) {
            if (cu6Var7 != null) {
                cu6Var7.l(j3);
                if (cu6Var7.m() == 0) {
                    cu6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = wz8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (cu6Var7 == null) {
                cu6Var7 = new cu6();
                cu6Var2.k(j, cu6Var7);
            }
            cu6Var7.k(j3, message2);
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
                pj4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().v2(j)) {
                if (draftMessage != null && (inputReplyTo = draftMessage.reply_to) != null && inputReplyTo.reply_to_msg_id != 0 && (message2 == null || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    final long m = (inputReplyTo.flags & 2) != 0 ? gl3.m(inputReplyTo.reply_to_peer_id) : j;
                    if (gl3.D(m)) {
                        user = getMessagesController().X1(Long.valueOf(m));
                        M0 = null;
                    } else {
                        M0 = getMessagesController().M0(Long.valueOf(-m));
                    }
                    if (user != null || M0 != null) {
                        final long j4 = dg2.T(M0) ? M0.id : 0L;
                        final int i = draftMessage.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: z37
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final l47 l47Var = l47.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = l47Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, l47Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            cu6 cu6Var8 = new cu6();
                                            cu6 cu6Var9 = new cu6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, l47Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            sr7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        sr7.c(message3, cu6Var8, cu6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                l47Var.getMessagesStorage().p(e4, true);
                                            }
                                            l47Var.getMessagesStorage().N0(cu6Var8, cu6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (message4 != null) {
                                        cm.f3(new g50((Object) l47Var, j6, j7, (Object) message4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                        tL_messages_getMessages.id.add(Integer.valueOf(i3));
                                        final byte b = 1;
                                        l47Var.getConnectionsManager().sendRequest(tL_messages_getMessages, new RequestDelegate() { // from class: n27
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (b) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                                cm.f3(new g50((Object) l47Var, j6, j7, (Object) message6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                            if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                                cm.f3(new g50((Object) l47Var, j6, j7, (Object) message7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                                    tL_channels_getMessages.channel = l47Var.getMessagesController().h1(j8);
                                    tL_channels_getMessages.id.add(Integer.valueOf(i3));
                                    final byte b3 = 0;
                                    l47Var.getConnectionsManager().sendRequest(tL_channels_getMessages, new RequestDelegate() { // from class: n27
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            TLRPC.Message message6;
                                            TLRPC.Message message7;
                                            switch (b3) {
                                                case 0:
                                                    if (tL_error == null) {
                                                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                        if (!messages_messages.messages.isEmpty() && (message6 = messages_messages.messages.get(0)) != null) {
                                                            cm.f3(new g50((Object) l47Var, j6, j7, (Object) message6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (tL_error == null) {
                                                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                                                        if (!messages_messages2.messages.isEmpty() && (message7 = messages_messages2.messages.get(0)) != null) {
                                                            cm.f3(new g50((Object) l47Var, j6, j7, (Object) message7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    pj4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(v18.Y0, Long.valueOf(j));
            }
        }
    }

    public final void W(String[] strArr, String str, boolean z, i47 i47Var, boolean z2) {
        X(strArr, str, z, i47Var, z2, false, false, false, null);
    }

    public final void X(final String[] strArr, final String str, final boolean z, final i47 i47Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            i47Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(m14.i);
            getMessagesStorage().a.b(new Runnable() { // from class: v27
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
                    l47 l47Var = l47.this;
                    String[] strArr2 = strArr;
                    i47 i47Var2 = i47Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = l47Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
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
                        pj4.g(e, true);
                        Collections.sort(arrayList2, new s15(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        cm.f3(new yf5(l47Var, strArr2, i47Var2, arrayList3, (byte) 29));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = m14.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((k14) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        h47 h47Var = new h47();
                                        h47Var.a = charSequence;
                                        h47Var.b = "";
                                        arrayList2.add(h47Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((h47) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = on6.D0().S0(lowerCase, false, false);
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
                            queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                h47 h47Var2 = new h47();
                                h47Var2.a = replace;
                                h47Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(h47Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new s15(arrayList, (byte) 2));
                    if (z2) {
                        cm.f3(new g37(i47Var2, arrayList2, str3, (byte) 1));
                    } else {
                        l47Var.Q(arrayList2, num, z3, z5, new g37(i47Var2, arrayList2, str3, (byte) 0));
                    }
                }
            });
        }
    }

    public final void X0(boolean z) {
        if (this.L1) {
            return;
        }
        if (!this.M1 || z) {
            final byte b = 0;
            final SharedPreferences l = fr1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = fr1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(W0(l));
            this.J1.addAll(W0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            TLRPC.TL_messages_getRecentReactions tL_messages_getRecentReactions = new TLRPC.TL_messages_getRecentReactions();
            tL_messages_getRecentReactions.hash = l.getLong("hash", 0L);
            tL_messages_getRecentReactions.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getRecentReactions, new RequestDelegate(this) { // from class: a37
                public final /* synthetic */ l47 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b4 = 0;
                            final l47 l47Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            cm.f3(new Runnable() { // from class: q37
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    l47 l47Var2 = l47Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = l47Var2.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                l47.W1(sharedPreferences2, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                l47Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = l47Var2.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                l47.W1(sharedPreferences2, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                l47Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final l47 l47Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            cm.f3(new Runnable() { // from class: q37
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    l47 l47Var22 = l47Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = l47Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                l47Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = l47Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                l47Var22.L1 = false;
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
            TLRPC.TL_messages_getTopReactions tL_messages_getTopReactions = new TLRPC.TL_messages_getTopReactions();
            tL_messages_getTopReactions.hash = l2.getLong("hash", 0L);
            tL_messages_getTopReactions.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getTopReactions, new RequestDelegate(this) { // from class: a37
                public final /* synthetic */ l47 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 0;
                            final l47 l47Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            cm.f3(new Runnable() { // from class: q37
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    l47 l47Var22 = l47Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = l47Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                l47Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = l47Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                l47Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final l47 l47Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            cm.f3(new Runnable() { // from class: q37
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    l47 l47Var22 = l47Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = l47Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(tL_messages_reactions.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                l47Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = l47Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_messages_reactions)) {
                                                TLRPC.TL_messages_reactions tL_messages_reactions2 = (TLRPC.TL_messages_reactions) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(tL_messages_reactions2.reactions);
                                                l47.W1(sharedPreferences22, tL_messages_reactions2.hash, tL_messages_reactions2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                l47Var22.L1 = false;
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

    public final void X1(cu6 cu6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new gh((Object) this, z, (Object) arrayList, (Object) cu6Var, (byte) 25));
    }

    public final ArrayList Y(CharSequence[] charSequenceArr, boolean z, boolean z2) {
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
                    CharSequence g22 = g2(0, i6 - i10, charSequenceArr[0]);
                    int length = substring.length() + i11 + (!substring.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence g23 = g2(length, indexOf, charSequenceArr[0]);
                        int i12 = indexOf + 3;
                        char charAt2 = i12 < charSequenceArr[0].length() ? charSequenceArr[0].charAt(i12) : (char) 0;
                        CharSequence charSequence = charSequenceArr[0];
                        CharSequence g24 = g2(i12 + ((charAt2 == ' ' || charAt2 == '\n') ? 1 : 0), charSequence.length(), charSequence);
                        if (g22.length() != 0) {
                            g22 = cm.C(g22, "\n");
                        } else {
                            i10 = 1;
                        }
                        if (g24.length() > 0 && g24.charAt(0) != '\n') {
                            g24 = cm.C("\n", g24);
                        }
                        if (g23.length() <= 0 || g23.charAt(g23.length() - 1) != '\n') {
                            i4 = 0;
                        } else {
                            g23 = g2(0, g23.length() - 1, g23);
                            i4 = 1;
                        }
                        if (!TextUtils.isEmpty(g23)) {
                            if (g23.length() > 1 && g23.charAt(0) == '\n') {
                                g23 = g23.subSequence(1, g23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = cm.C(g22, g23, g24);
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
                        if (!(charSequence2 instanceof Spanned) || ((xn2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), xn2.class)).length <= 0) {
                            CharSequence g25 = g2(0, i6, charSequenceArr[0]);
                            CharSequence g26 = g2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = cm.C(g25, g26, g2(indexOf + 1, charSequence3.length(), charSequence3));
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
            CharSequence g27 = g2(0, i6, charSequenceArr[0]);
            CharSequence charSequence4 = charSequenceArr[0];
            charSequenceArr[0] = cm.C(g27, g2(i6 + 2, charSequence4.length(), charSequence4));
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
            b5c[] b5cVarArr = (b5c[]) spanned.getSpans(0, charSequence5.length(), b5c.class);
            if (b5cVarArr != null && b5cVarArr.length > 0) {
                for (b5c b5cVar : b5cVarArr) {
                    int spanStart = spanned.getSpanStart(b5cVar);
                    int spanEnd = spanned.getSpanEnd(b5cVar);
                    if (!A(spanStart, arrayList, false) && !A(spanEnd, arrayList, true)) {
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
                        e(b5cVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            grc[] grcVarArr = (grc[]) spanned.getSpans(0, charSequenceArr[0].length(), grc.class);
            if (grcVarArr != null && grcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < grcVarArr.length; i16++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    ep7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.q1(messagesController.X1(Utilities.A(grcVarArr[i16].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(grcVarArr[i16]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(grcVarArr[i16]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            frc[] frcVarArr = (frc[]) spanned.getSpans(0, charSequenceArr[0].length(), frc.class);
            if (frcVarArr != null && frcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < frcVarArr.length; i17++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(frcVarArr[i17]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(frcVarArr[i17]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = frcVarArr[i17].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    a5c a5cVar = frcVarArr[i17].a;
                    if (a5cVar != null) {
                        int i18 = a5cVar.a;
                        int i19 = tL_messageEntityTextUrl.offset;
                        e(i18, i19, tL_messageEntityTextUrl.length + i19, arrayList);
                    }
                }
            }
            cn[] cnVarArr = (cn[]) spanned.getSpans(0, charSequenceArr[0].length(), cn.class);
            if (cnVarArr != null && cnVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (cn cnVar : cnVarArr) {
                    if (cnVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(cnVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(cnVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = cnVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = cnVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                }
            }
            xn2[] xn2VarArr = (xn2[]) spanned.getSpans(0, charSequenceArr[0].length(), xn2.class);
            if (xn2VarArr != null && xn2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (xn2 xn2Var : xn2VarArr) {
                    if (xn2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(xn2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(xn2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = xn2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                    }
                }
            }
            rh9[] rh9VarArr = (rh9[]) spanned.getSpans(0, charSequenceArr[0].length(), rh9.class);
            if (rh9VarArr != null && rh9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (rh9 rh9Var : rh9VarArr) {
                    if (rh9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(rh9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(rh9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = rh9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            pj4.g(e4, true);
                        }
                    }
                }
            }
            hw4[] hw4VarArr = (hw4[]) spanned.getSpans(0, charSequenceArr[0].length(), hw4.class);
            if (hw4VarArr != null && hw4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (hw4 hw4Var : hw4VarArr) {
                    if (hw4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(hw4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(hw4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = hw4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            pj4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                cm.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i20 = 0; i20 < uRLSpanArr.length; i20++) {
                        URLSpan uRLSpan = uRLSpanArr[i20];
                        if (!(uRLSpan instanceof frc) && !(uRLSpan instanceof grc) && !(uRLSpan instanceof hw4)) {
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
                        i = (cm.C1(start, end, i21, messageEntity2.length + i21) && ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) || (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            pj4.g(th, true);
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
            charSequence6 = l1(l1(l1(charSequence6, X1, arrayList, new nn6((byte) 13)), Y1, arrayList, new nn6((byte) 14)), Z1, arrayList, new nn6((byte) 15));
            if (z) {
                charSequence6 = l1(charSequence6, a2, arrayList, new nn6((byte) 16));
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
    /* JADX WARN: Type inference failed for: r0v9, types: [org.telegram.tgnet.TLRPC$TL_messages_getFavedStickers] */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.telegram.tgnet.TLRPC$TL_messages_getStickers] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.tgnet.TLRPC$TL_messages_getStickers] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(boolean z, boolean z2, boolean z3, int i) {
        ?? tL_messages_getStickers;
        TLRPC.TL_messages_getRecentStickers tL_messages_getRecentStickers;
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
            getMessagesStorage().a.b(new x37(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).e4;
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
            TLRPC.TL_messages_getSavedGifs tL_messages_getSavedGifs = new TLRPC.TL_messages_getSavedGifs();
            tL_messages_getSavedGifs.hash = p(v18.d3, this.m0);
            getConnectionsManager().sendRequest(tL_messages_getSavedGifs, new k37(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? tL_messages_getFavedStickers = new TLRPC.TL_messages_getFavedStickers();
            tL_messages_getFavedStickers.hash = p(v18.d3, arrayListArr[i]);
            tL_messages_getRecentStickers = tL_messages_getFavedStickers;
        } else {
            if (i == 3) {
                tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                tL_messages_getStickers.emoticon = "👋".concat(m14.c("⭐"));
                tL_messages_getStickers.hash = p(v18.d3, arrayListArr[i]);
            } else if (i == 7) {
                tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                tL_messages_getStickers.emoticon = "📂".concat(m14.c("⭐"));
                tL_messages_getStickers.hash = p(v18.d3, arrayListArr[i]);
            } else {
                TLRPC.TL_messages_getRecentStickers tL_messages_getRecentStickers2 = new TLRPC.TL_messages_getRecentStickers();
                tL_messages_getRecentStickers2.hash = p(v18.d3, arrayListArr[i]);
                tL_messages_getRecentStickers2.attached = i == 1;
                tL_messages_getRecentStickers = tL_messages_getRecentStickers2;
            }
            tL_messages_getRecentStickers = tL_messages_getStickers;
        }
        getConnectionsManager().sendRequest(tL_messages_getRecentStickers, new k37(this, i, b3));
    }

    public final void Y1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
            return;
        }
        getMessagesStorage().a.b(new o17(this, tL_messages_stickerSet, (byte) 3));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new k17(this, (byte) 4));
    }

    public final long Z() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayListArr[0].get(i)).set;
            if (!stickerSet.archived) {
                j = r(j, stickerSet.id);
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
    public final void Z0(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, lbc r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l47.Z0(java.util.ArrayList, long, int, long, java.lang.Runnable, int, lbc):void");
    }

    public final boolean Z1() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final TLRPC.TL_messages_stickerSet a0(TLRPC.StickerSet stickerSet) {
        TLRPC.StickerSet stickerSet2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(stickerSet.id);
        if (tL_messages_stickerSet == null) {
            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.Q.f(stickerSet.id);
            if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                if (stickerSet2.hash != stickerSet.hash) {
                    O0(stickerSet, false);
                }
                return tL_messages_stickerSet;
            }
            O0(stickerSet, true);
        }
        return tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1() {
        Throwable th;
        TLRPC.TL_emojiList tL_emojiList;
        SharedPreferences l = fr1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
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
                    pj4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getChannelRestrictedStatusEmojis getchannelrestrictedstatusemojis = new TL_account.getChannelRestrictedStatusEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    getConnectionsManager().sendRequest(getchannelrestrictedstatusemojis, new j17(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                tL_emojiList = null;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 != null || System.currentTimeMillis() - j > 86400000) {
            TL_account.getChannelRestrictedStatusEmojis getchannelrestrictedstatusemojis2 = new TL_account.getChannelRestrictedStatusEmojis();
            if (tL_emojiList2 != null) {
                getchannelrestrictedstatusemojis2.hash = tL_emojiList2.hash;
            }
            getConnectionsManager().sendRequest(getchannelrestrictedstatusemojis2, new j17(this, l, b));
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
    public final void a2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final TLRPC.User user, final TLRPC.Chat chat, final boolean z2, final vk9 vk9Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        vk9 vk9Var2;
        SparseArray[] sparseArrayArr;
        int i6;
        boolean z4;
        final String str3;
        final int i7;
        final int i8;
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        int f1;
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
                getNotificationCenter().k(v18.L0, Integer.valueOf(i));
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
            int i9 = v18.J0;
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
                ug7 ug7Var = (ug7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(ug7Var.f1()), Integer.valueOf(e0()), Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(this.i1), Integer.valueOf(k0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                ug7 ug7Var2 = (ug7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(ug7Var2.f1()), Integer.valueOf(e0()), Long.valueOf(ug7.B0(ug7Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(k0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str4 = this.h1;
            ug7 ug7Var3 = (ug7) y40.g(1, arrayList);
            if (ug7.B0(ug7Var3.k) != j || zArr[0]) {
                f1 = ug7.B0(ug7Var3.k) == j3 ? ug7Var3.f1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                f1 = ug7Var3.f1();
                j8 = j;
            }
            j6 = j8;
            i4 = f1;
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
                    vk9Var2 = vk9Var;
                    sparseArrayArr = sparseArrayArr2;
                } else {
                    if (j3 != j5) {
                        TLRPC.InputPeer j1 = getMessagesController().j1(j3);
                        final TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.peer = j1;
                        this.R0 = j3;
                        int i12 = i5;
                        tL_messages_search.limit = i12;
                        tL_messages_search.q = str2;
                        if (user != null) {
                            tL_messages_search.from_id = ep7.n1(user);
                            tL_messages_search.flags |= i12;
                        } else if (chat != null) {
                            tL_messages_search.from_id = ep7.l1(chat);
                            tL_messages_search.flags |= i12;
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().B2(j6)) {
                                tL_messages_search.saved_peer_id = getMessagesController().j1(j4);
                                tL_messages_search.flags |= 4;
                            } else {
                                tL_messages_search.top_msg_id = (int) j4;
                                tL_messages_search.flags |= 2;
                            }
                        }
                        if (vk9Var != null) {
                            tL_messages_search.saved_reaction.add(vk9Var.g());
                            tL_messages_search.flags |= 8;
                        }
                        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                        this.Q0 = getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: s37
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                final l47 l47Var = l47.this;
                                final long j9 = j3;
                                final TLRPC.TL_messages_search tL_messages_search2 = tL_messages_search;
                                final long j10 = j;
                                final int i13 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final TLRPC.User user3 = user;
                                final TLRPC.Chat chat3 = chat;
                                final boolean z6 = z2;
                                final vk9 vk9Var3 = vk9Var;
                                cm.f3(new Runnable() { // from class: r17
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        l47 l47Var2 = l47.this;
                                        int[] iArr2 = l47Var2.a1;
                                        boolean[] zArr2 = l47Var2.b1;
                                        long j12 = l47Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            l47Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            TLRPC.TL_messages_search tL_messages_search3 = tL_messages_search2;
                                            long j14 = j10;
                                            int i14 = i13;
                                            byte b3 = b;
                                            long j15 = j11;
                                            TLRPC.User user4 = user3;
                                            TLRPC.Chat chat4 = chat3;
                                            boolean z7 = z6;
                                            vk9 vk9Var4 = vk9Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                l47Var2.a2(tL_messages_search3.q, j14, j13, i14, b3, j15, true, user4, chat4, z7, vk9Var4);
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                zArr2[1] = messages_messages.messages.isEmpty();
                                                iArr2[1] = messages_messages instanceof TLRPC.TL_messages_messagesSlice ? messages_messages.count : messages_messages.messages.size();
                                                l47Var2.a2(tL_messages_search3.q, j14, j13, i14, b3, j15, true, user4, chat4, z7, vk9Var4);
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
                    vk9Var2 = vk9Var;
                    sparseArrayArr = sparseArrayArr2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final TLRPC.TL_messages_search tL_messages_search2 = new TLRPC.TL_messages_search();
                tL_messages_search2.peer = getMessagesController().j1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = user2;
                this.Y0 = chat2;
                this.S0 = j4;
                this.U0 = vk9Var2;
                tL_messages_search2.limit = 21;
                tL_messages_search2.q = str2 == null ? str2 : "";
                tL_messages_search2.offset_id = i4;
                if (user2 == null) {
                    tL_messages_search2.from_id = ep7.n1(user2);
                    tL_messages_search2.flags |= 1;
                } else if (chat2 != null) {
                    tL_messages_search2.from_id = ep7.l1(chat2);
                    tL_messages_search2.flags |= 1;
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || vk9Var2 == null || !z5) {
                    str3 = str2;
                    i7 = i6;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    ep7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    cu6 cu6Var = messagesController.X4;
                    if (cu6Var != null && (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) cu6Var.f(j9)) != null) {
                        for (int i13 = 0; i13 < tL_messages_savedReactionsTags.tags.size(); i13++) {
                            if (vk9Var2.f(tL_messages_savedReactionsTags.tags.get(i13).reaction)) {
                                i8 = tL_messages_savedReactionsTags.tags.get(i13).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(tL_messages_search2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    sr7 messagesStorage = getMessagesStorage();
                    TLRPC.Reaction g = vk9Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    vvc vvcVar = new vvc() { // from class: t37
                        @Override // vvc
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            l47 l47Var = l47.this;
                            if (i7 == l47Var.V0) {
                                l47Var.l1 = arrayList3.size() == i8;
                                l47Var.k1 = false;
                                l47Var.getMessagesController().k4(arrayList4, true);
                                l47Var.getMessagesController().d4(arrayList5, true);
                                rm.g(l47Var.currentAccount).d(arrayList6);
                                l47Var.e1 = arrayList3;
                                l47Var.n2();
                                l47Var.getNotificationCenter().k(v18.J0, Integer.valueOf(i), 0, Integer.valueOf(l47Var.e0()), Long.valueOf(j), Integer.valueOf(l47Var.i1), Integer.valueOf(l47Var.k0()), Boolean.TRUE);
                            }
                        }
                    };
                    iu3 iu3Var = messagesStorage.a;
                    String str5 = str2;
                    er7 er7Var = new er7(messagesStorage, str5, j10, g, v18.W4, size, true, vvcVar);
                    str3 = str5;
                    iu3Var.b(er7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().B2(j6)) {
                        tL_messages_search2.saved_peer_id = getMessagesController().j1(this.S0);
                        tL_messages_search2.flags |= 4;
                    } else {
                        tL_messages_search2.top_msg_id = (int) this.S0;
                        tL_messages_search2.flags |= 2;
                    }
                }
                if (vk9Var != null) {
                    tL_messages_search2.saved_reaction.add(vk9Var.g());
                    tL_messages_search2.flags |= 8;
                }
                tL_messages_search2.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                this.h1 = str3;
                final int i14 = i7;
                final TLRPC.User user3 = user2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(tL_messages_search2, new RequestDelegate() { // from class: u37
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                        final ArrayList arrayList3 = new ArrayList();
                        final l47 l47Var = l47.this;
                        final TLRPC.TL_messages_search tL_messages_search3 = tL_messages_search2;
                        boolean z8 = z6;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int min = Math.min(messages_messages.messages.size(), tL_messages_search3.limit - 1);
                            int i15 = 0;
                            while (i15 < min) {
                                boolean z9 = z8;
                                ug7 ug7Var4 = new ug7(l47Var.currentAccount, messages_messages.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (ug7Var4.E2()) {
                                    ug7Var4.T2 = true;
                                }
                                ug7Var4.R5(str3, !z7);
                                arrayList3.add(ug7Var4);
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
                        cm.f3(new Runnable() { // from class: s17
                            @Override // java.lang.Runnable
                            public final void run() {
                                final l47 l47Var2 = l47.this;
                                if (i16 == l47Var2.V0) {
                                    l47Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        l47Var2.j1 = false;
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
                                        l47Var2.getMessagesStorage().q1(messages_messages2.users, messages_messages2.chats, true, true);
                                        l47Var2.getMessagesController().k4(messages_messages2.users, false);
                                        l47Var2.getMessagesController().d4(messages_messages2.chats, false);
                                        final TLRPC.TL_messages_search tL_messages_search4 = tL_messages_search3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i19 = i17;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final TLRPC.User user5 = user4;
                                        final TLRPC.Chat chat4 = chat3;
                                        Runnable runnable = new Runnable() { // from class: h27
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                l47 l47Var3 = l47.this;
                                                boolean[] zArr2 = l47Var3.b1;
                                                int[] iArr2 = l47Var3.a1;
                                                ArrayList arrayList5 = l47Var3.c1;
                                                SparseArray[] sparseArrayArr3 = l47Var3.f1;
                                                ArrayList arrayList6 = l47Var3.d1;
                                                TLRPC.TL_messages_search tL_messages_search5 = tL_messages_search4;
                                                int i20 = tL_messages_search5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i21 = i19;
                                                boolean z15 = true;
                                                if (i20 == 0 && j21 == j22) {
                                                    l47Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr3[0].clear();
                                                    sparseArrayArr3[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    l47Var3.getNotificationCenter().k(v18.L0, Integer.valueOf(i21));
                                                } else {
                                                    j20 = j22;
                                                }
                                                TLRPC.messages_Messages messages_messages3 = messages_messages2;
                                                int min2 = Math.min(messages_messages3.messages.size(), tL_messages_search5.limit - 1);
                                                int i22 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i22 >= min2) {
                                                        break;
                                                    }
                                                    ug7 ug7Var5 = (ug7) arrayList4.get(i22);
                                                    arrayList6.add(ug7Var5);
                                                    int i23 = min2;
                                                    sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(ug7Var5.f1(), ug7Var5);
                                                    i22++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i23;
                                                    sparseArrayArr3 = sparseArrayArr3;
                                                }
                                                l47Var3.n2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = messages_messages3.messages.size() < tL_messages_search5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((messages_messages3 instanceof TLRPC.TL_messages_messagesSlice) || (messages_messages3 instanceof TLRPC.TL_messages_channelMessages)) ? messages_messages3.count : messages_messages3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i24 = v18.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    v18 notificationCenter = l47Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i21);
                                                    Integer valueOf2 = Integer.valueOf(l47Var3.e0());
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
                                                    if (l47Var3.i1 >= arrayList5.size()) {
                                                        l47Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    ug7 ug7Var6 = (ug7) arrayList5.get(l47Var3.i1);
                                                    v18 notificationCenter2 = l47Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i21);
                                                    Integer valueOf5 = Integer.valueOf(ug7Var6.f1());
                                                    Integer valueOf6 = Integer.valueOf(l47Var3.e0());
                                                    Long valueOf7 = Long.valueOf(ug7.B0(ug7Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(l47Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(l47Var3.k0());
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
                                                    v18 notificationCenter3 = l47Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i21);
                                                    Integer valueOf12 = Integer.valueOf(l47Var3.e0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(l47Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(l47Var3.k0());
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
                                                    l47Var3.a2(l47Var3.h1, j20, j23, i21, 0, j19, true, user5, chat4, z17, l47Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            l47Var2.Z0(arrayList4, j17, 0, l47Var2.S0, runnable, i19, null);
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
        vk9Var2 = vk9Var;
        sparseArrayArr = sparseArrayArr2;
        final TLRPC.TL_messages_search tL_messages_search22 = new TLRPC.TL_messages_search();
        tL_messages_search22.peer = getMessagesController().j1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = user2;
        this.Y0 = chat2;
        this.S0 = j4;
        this.U0 = vk9Var2;
        tL_messages_search22.limit = 21;
        tL_messages_search22.q = str2 == null ? str2 : "";
        tL_messages_search22.offset_id = i4;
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
        if (vk9Var != null) {
        }
        tL_messages_search22.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        this.h1 = str3;
        final int i142 = i7;
        final TLRPC.User user32 = user2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(tL_messages_search22, new RequestDelegate() { // from class: u37
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ArrayList arrayList3 = new ArrayList();
                final l47 l47Var = l47.this;
                final TLRPC.TL_messages_search tL_messages_search3 = tL_messages_search22;
                boolean z8 = z62;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int min = Math.min(messages_messages.messages.size(), tL_messages_search3.limit - 1);
                    int i15 = 0;
                    while (i15 < min) {
                        boolean z9 = z8;
                        ug7 ug7Var4 = new ug7(l47Var.currentAccount, messages_messages.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (ug7Var4.E2()) {
                            ug7Var4.T2 = true;
                        }
                        ug7Var4.R5(str3, !z72);
                        arrayList3.add(ug7Var4);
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
                cm.f3(new Runnable() { // from class: s17
                    @Override // java.lang.Runnable
                    public final void run() {
                        final l47 l47Var2 = l47.this;
                        if (i16 == l47Var2.V0) {
                            l47Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                l47Var2.j1 = false;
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
                                l47Var2.getMessagesStorage().q1(messages_messages2.users, messages_messages2.chats, true, true);
                                l47Var2.getMessagesController().k4(messages_messages2.users, false);
                                l47Var2.getMessagesController().d4(messages_messages2.chats, false);
                                final TLRPC.TL_messages_search tL_messages_search4 = tL_messages_search3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i19 = i17;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final TLRPC.User user5 = user4;
                                final TLRPC.Chat chat4 = chat3;
                                Runnable runnable = new Runnable() { // from class: h27
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        l47 l47Var3 = l47.this;
                                        boolean[] zArr2 = l47Var3.b1;
                                        int[] iArr2 = l47Var3.a1;
                                        ArrayList arrayList5 = l47Var3.c1;
                                        SparseArray[] sparseArrayArr3 = l47Var3.f1;
                                        ArrayList arrayList6 = l47Var3.d1;
                                        TLRPC.TL_messages_search tL_messages_search5 = tL_messages_search4;
                                        int i20 = tL_messages_search5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i21 = i19;
                                        boolean z15 = true;
                                        if (i20 == 0 && j21 == j22) {
                                            l47Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr3[0].clear();
                                            sparseArrayArr3[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            l47Var3.getNotificationCenter().k(v18.L0, Integer.valueOf(i21));
                                        } else {
                                            j20 = j22;
                                        }
                                        TLRPC.messages_Messages messages_messages3 = messages_messages2;
                                        int min2 = Math.min(messages_messages3.messages.size(), tL_messages_search5.limit - 1);
                                        int i22 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i22 >= min2) {
                                                break;
                                            }
                                            ug7 ug7Var5 = (ug7) arrayList4.get(i22);
                                            arrayList6.add(ug7Var5);
                                            int i23 = min2;
                                            sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(ug7Var5.f1(), ug7Var5);
                                            i22++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i23;
                                            sparseArrayArr3 = sparseArrayArr3;
                                        }
                                        l47Var3.n2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = messages_messages3.messages.size() < tL_messages_search5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((messages_messages3 instanceof TLRPC.TL_messages_messagesSlice) || (messages_messages3 instanceof TLRPC.TL_messages_channelMessages)) ? messages_messages3.count : messages_messages3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i24 = v18.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            v18 notificationCenter = l47Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i21);
                                            Integer valueOf2 = Integer.valueOf(l47Var3.e0());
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
                                            if (l47Var3.i1 >= arrayList5.size()) {
                                                l47Var3.i1 = arrayList5.size() - 1;
                                            }
                                            ug7 ug7Var6 = (ug7) arrayList5.get(l47Var3.i1);
                                            v18 notificationCenter2 = l47Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i21);
                                            Integer valueOf5 = Integer.valueOf(ug7Var6.f1());
                                            Integer valueOf6 = Integer.valueOf(l47Var3.e0());
                                            Long valueOf7 = Long.valueOf(ug7.B0(ug7Var6.k));
                                            Integer valueOf8 = Integer.valueOf(l47Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(l47Var3.k0());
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
                                            v18 notificationCenter3 = l47Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i21);
                                            Integer valueOf12 = Integer.valueOf(l47Var3.e0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(l47Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(l47Var3.k0());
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
                                            l47Var3.a2(l47Var3.h1, j20, j23, i21, 0, j19, true, user5, chat4, z17, l47Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    l47Var2.Z0(arrayList4, j17, 0, l47Var2.S0, runnable, i19, null);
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

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        long j = tL_messages_stickerSet.set.id;
        cu6 cu6Var = this.M;
        if (cu6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            int i = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, tL_messages_stickerSet);
            cu6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
            cu6 cu6Var2 = new cu6();
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                cu6Var2.k(document.id, document);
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
                    TLRPC.Document document2 = (TLRPC.Document) cu6Var2.f(l.longValue());
                    if (document2 != null) {
                        arrayList.add(document2);
                    }
                }
            }
            this.b0[i] = s(arrayListArr[i]);
            getNotificationCenter().k(v18.z0, Integer.valueOf(i), Boolean.TRUE);
            c1(i, false, true);
        }
    }

    public final void b1(boolean z) {
        if (this.N1) {
            return;
        }
        if (!this.O1 || z) {
            SharedPreferences l = fr1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(W0(l));
            this.N1 = true;
            this.O1 = true;
            TLRPC.TL_messages_getDefaultTagReactions tL_messages_getDefaultTagReactions = new TLRPC.TL_messages_getDefaultTagReactions();
            tL_messages_getDefaultTagReactions.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getDefaultTagReactions, new j17(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(boolean z, String str, yvc yvcVar) {
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        if (z) {
            TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
            tL_messages_searchEmojiStickerSets.q = str;
            tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
        } else {
            TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
            tL_messages_searchStickerSets2.q = str;
            tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
        }
        getConnectionsManager().sendRequestTyped(tL_messages_searchStickerSets, new tc((byte) 0), new d45(yvcVar, (byte) 1));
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
        if ((this.m0.size() > getMessagesController().q4.d1.f() && !ztc.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().q4.e1.f()) {
            getMessagesStorage().a.b(new n17(this, (TLRPC.Document) nk4.n(1, this.m0), (byte) 1));
            if (z) {
                cm.f3(new nd6(document, (byte) 25));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        A1(0, arrayList2, true, i, false);
    }

    public final void c1(int i, boolean z, boolean z2) {
        d1(i, z, z2, false, null);
    }

    public final j47 c2(boolean z, String str, String str2, yvc yvcVar, boolean z2) {
        j47 j47Var = new j47(str, str2, z);
        k47 k47Var = (k47) this.W1.get(j47Var);
        if (k47Var == null || (k47Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(j47Var)) {
                hashMap.put(j47Var, 0);
                d0(this.currentAccount).W(new String[]{str}, str2, true, new ou((Object) this, (Object) j47Var, (Object) k47Var, (Object) yvcVar, (byte) 15), false);
                return j47Var;
            }
        }
        if (k47Var != null) {
            yvcVar.a(k47Var.a);
            return j47Var;
        }
        yvcVar.a(new ArrayList());
        return j47Var;
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        if (i != 3) {
            if (ug7.y4(document) || ug7.P2(document, true)) {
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
                int i6 = v18.U4;
                if (i == 2) {
                    if (z) {
                        v18.e().k(i6, 0, document, 4);
                    } else {
                        v18.e().k(i6, 0, document, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    TLRPC.TL_messages_faveSticker tL_messages_faveSticker = new TLRPC.TL_messages_faveSticker();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_messages_faveSticker.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tL_messages_faveSticker.unfave = z;
                    getConnectionsManager().sendRequest(tL_messages_faveSticker, new sh5(this, obj, tL_messages_faveSticker, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        v18.e().k(i6, 0, document, 3);
                        TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = new TLRPC.TL_messages_saveRecentSticker();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveRecentSticker.id = tL_inputDocument2;
                        tL_inputDocument2.id = document.id;
                        tL_inputDocument2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        tL_inputDocument2.file_reference = bArr2;
                        if (bArr2 == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveRecentSticker.unsave = true;
                        getConnectionsManager().sendRequest(tL_messages_saveRecentSticker, new sh5(this, obj, tL_messages_saveRecentSticker, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new fj4(this, i, z ? document : (TLRPC.Document) nk4.n(1, arrayListArr[i]), b));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    A1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(v18.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1(int i, boolean z, boolean z2, boolean z3, yvc yvcVar) {
        long j;
        TLRPC.TL_messages_getMaskStickers tL_messages_getMaskStickers;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new ou1(this, i, z2, yvcVar);
                return;
            } else {
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (yvcVar != null) {
                    yvcVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            F0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new rh5((Object) this, i, (Object) yvcVar, (byte) 7));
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
            t1(i, tL_messages_allStickers, new ip0(yvcVar, b));
            return;
        }
        if (i == 4) {
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetAnimatedEmoji();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new qn7((Object) this, i, (Object) yvcVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            TLRPC.TL_messages_getAllStickers tL_messages_getAllStickers = new TLRPC.TL_messages_getAllStickers();
            j = z2 ? 0L : jArr[i];
            tL_messages_getAllStickers.hash = j;
            tL_messages_getMaskStickers = tL_messages_getAllStickers;
        } else if (i == 5) {
            TLRPC.TL_messages_getEmojiStickers tL_messages_getEmojiStickers = new TLRPC.TL_messages_getEmojiStickers();
            j = z2 ? 0L : jArr[i];
            tL_messages_getEmojiStickers.hash = j;
            tL_messages_getMaskStickers = tL_messages_getEmojiStickers;
        } else {
            TLRPC.TL_messages_getMaskStickers tL_messages_getMaskStickers2 = new TLRPC.TL_messages_getMaskStickers();
            j = z2 ? 0L : jArr[i];
            tL_messages_getMaskStickers2.hash = j;
            tL_messages_getMaskStickers = tL_messages_getMaskStickers2;
        }
        getConnectionsManager().sendRequest(tL_messages_getMaskStickers, new bh((Object) this, i, (Object) yvcVar, j, (byte) 3));
    }

    public final void d2(String str) {
        ep7.s1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int e0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        return this.i1 > 0 ? i | 2 : i;
    }

    public final void e1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (hashSet.contains(str)) {
            return;
        }
        if (!z || this.U.get(str) == null) {
            hashSet.add(str);
            if (z2) {
                getMessagesStorage().a.b(new t17(this, str, z, (byte) 1));
                return;
            }
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            if (Objects.equals(getUserConfig().f0, str)) {
                tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetPremiumGifts();
            } else if (z) {
                TLRPC.TL_inputStickerSetDice tL_inputStickerSetDice = new TLRPC.TL_inputStickerSetDice();
                tL_inputStickerSetDice.emoticon = str;
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetDice;
            } else {
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_inputStickerSetShortName.short_name = str;
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
            }
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new el1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void e2(long j, long j3, float f, float f3) {
        g47 U = U(j, j3);
        if (U != null) {
            if (Math.abs(U.d - f) >= 0.001f || Math.abs(U.e - f3) >= 0.001f) {
                U.d = f;
                U.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", U.toString()).apply();
            }
        }
    }

    public final void f0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || gl3.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: u27
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    l47 l47Var;
                    int i6 = i3;
                    long j5 = j3;
                    l47 l47Var2 = l47.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = l47Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = l47Var2.getMessagesStorage().b;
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
                        if (i4 == -1 && gl3.B(j6)) {
                            SQLiteCursor queryFinalized2 = l47Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                l47Var2.L1(b, i7, j6, j4);
                                l47Var = l47Var2;
                            } else {
                                j4 = j5;
                                l47Var = l47Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            l47Var = l47Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        cm.f3(new g27(l47Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        pj4.g(e, z2);
                    }
                }
            });
            return;
        }
        TLRPC.TL_messages_getSearchCounters tL_messages_getSearchCounters = new TLRPC.TL_messages_getSearchCounters();
        if (i == 0) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPhotoVideo());
        } else if (i == 1) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterDocument());
        } else if (i == 2) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterRoundVoice());
        } else if (i == 3) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterUrl());
        } else if (i == 4) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterMusic());
        } else if (i == 5) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterGif());
        } else if (i == 8) {
            tL_messages_getSearchCounters.filters.add(new TLRPC.TL_inputMessagesFilterPoll());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                tL_messages_getSearchCounters.saved_peer_id = getMessagesController().j1(j3);
                tL_messages_getSearchCounters.flags |= 4;
            } else {
                tL_messages_getSearchCounters.top_msg_id = (int) j3;
                tL_messages_getSearchCounters.flags |= 1;
            }
        }
        tL_messages_getSearchCounters.peer = getMessagesController().j1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getSearchCounters, new RequestDelegate() { // from class: m17
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    cm.f3(new g27(l47.this, j, false, ((TLRPC.TL_messages_searchCounter) vector.objects.get(0)).count, i, 0, j3, i3));
                }
            }
        }), i3);
    }

    public final void f1(boolean z, boolean z2) {
        ArrayList[] arrayListArr = this.y0;
        if (arrayListArr[z ? 1 : 0].isEmpty()) {
            return;
        }
        arrayListArr[z ? 1 : 0].clear();
        ArrayList[] arrayListArr2 = this.w0;
        long q = q(arrayListArr2[z ? 1 : 0], z);
        long[] jArr = this.t0;
        jArr[z ? 1 : 0] = q;
        byte b = 0;
        getNotificationCenter().k(z ? v18.C0 : v18.B0, new Object[0]);
        K1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_readFeaturedStickers(), new hi2(b));
        }
    }

    public final void f2(xf0 xf0Var, String str, String str2, String str3) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = str;
        d0(this.currentAccount).m0(tL_inputStickerSetShortName, 0, false, false, new sd(str2, xf0Var, str3, (byte) 28));
    }

    public final void g0(long j, int i, long j3) {
        getMessagesStorage().a.b(new e50((kh0) this, j3, j, i, (byte) 3));
    }

    public final void g1(long j) {
        byte b = 0;
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            TLRPC.TL_messages_readFeaturedStickers tL_messages_readFeaturedStickers = new TLRPC.TL_messages_readFeaturedStickers();
            tL_messages_readFeaturedStickers.id.add(Long.valueOf(j));
            getConnectionsManager().sendRequest(tL_messages_readFeaturedStickers, new hi2(b));
            cm.g3(new l27(this, j, (byte) 1), 1000L);
        }
    }

    public final void h1(long j, boolean z) {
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

    public final void h2(long j, long j3, boolean z) {
        g47 U = U(j, j3);
        if (U == null || U.c == z) {
            return;
        }
        U.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", U.toString()).apply();
    }

    public final Integer i0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList;
        double d;
        int i;
        double d3;
        n49 n49Var;
        m49 m49Var;
        m49 m49Var2;
        double d4;
        int i3;
        n49 n49Var2;
        m49 m49Var3;
        if ((z && (!yj0.h().j() || yj0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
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
                m49Var2 = null;
                if (tL_premiumSubscriptionOption2.months == 1) {
                    if (g31.b()) {
                    }
                    d4 = tL_premiumSubscriptionOption2.amount;
                    i3 = tL_premiumSubscriptionOption2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (tL_premiumSubscriptionOption2.current) {
                m49Var2 = null;
                if (Objects.equals(tL_premiumSubscriptionOption2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), yj0.h().e)) {
                    if (!g31.b() || (n49Var2 = yj0.l) == null) {
                        d4 = tL_premiumSubscriptionOption2.amount;
                        i3 = tL_premiumSubscriptionOption2.months;
                    } else {
                        ArrayList arrayList3 = n49Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                m49Var3 = m49Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            m49Var3 = (m49) obj;
                            String str = ((k49) m49Var3.b.a.get(0)).d;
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
                        if (m49Var3 == null) {
                            d4 = tL_premiumSubscriptionOption2.amount;
                            i3 = tL_premiumSubscriptionOption2.months;
                        } else {
                            d4 = ((k49) m49Var3.b.a.get(0)).b;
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
                if (g31.b() || (n49Var = yj0.l) == null) {
                    arrayList = arrayList4;
                    d = tL_premiumSubscriptionOption4.amount;
                    i = tL_premiumSubscriptionOption4.months;
                } else {
                    ArrayList arrayList5 = n49Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            m49Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        m49Var = (m49) obj2;
                        String str2 = ((k49) m49Var.b.a.get(i4)).d;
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
                    if (m49Var == null) {
                        d3 = tL_premiumSubscriptionOption4.amount / tL_premiumSubscriptionOption4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((k49) m49Var.b.a.get(0)).b;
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

    public final void i1(long j, boolean z) {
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

    public final void i2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        j2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList j0(int i, boolean z) {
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

    public final void j1(long j, boolean z, boolean z2) {
        int i = z ? 5 : z2 ? 1 : 0;
        ArrayList t0 = t0(i);
        if (t0 != null) {
            for (int i3 = 0; i3 < t0.size(); i3++) {
                if (((TLRPC.TL_messages_stickerSet) t0.get(i3)).set.id == j) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i3);
                    t0.remove(i3);
                    t0.add(0, tL_messages_stickerSet);
                    getNotificationCenter().k(v18.z0, Integer.valueOf(i), Boolean.FALSE);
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
    public final void j2(final Context context, final TLObject tLObject, final TLRPC.Document document, final int i, final e eVar, final FrameLayout frameLayout, final boolean z, boolean z2, final Runnable runnable, boolean z3) {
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
        cu6 cu6Var = this.M;
        if (z4) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet2.set;
        } else {
            if (!(tLObject instanceof TLRPC.StickerSetCovered)) {
                dz1.c(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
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
                            cu6Var.l(tL_messages_stickerSet4.set.id);
                            this.N.l(tL_messages_stickerSet4.set.id);
                            this.R.remove(tL_messages_stickerSet4.set.short_name);
                        }
                        i5 = i4;
                    } else {
                        i4++;
                        tL_messages_stickerSet = tL_messages_stickerSet3;
                    }
                }
                long s = s(arrayListArr[i3]);
                this.b0[i3] = s;
                int i6 = i3;
                N1(i6, this.c0[i3], s, arrayListArr[i3]);
                final int i7 = i6;
                cu6 cu6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) cu6Var2.f(stickerSet2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        k2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    k2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, false);
                } else {
                    elb elbVar = new elb(context, tLObject, 1, i, document, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    i1(stickerSet2.id, true);
                    u41 u41Var = new u41(null, context, false);
                    final int i8 = i5;
                    final TLRPC.StickerSet stickerSet3 = stickerSet2;
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = tL_messages_stickerSet3;
                    u41Var.b = new Runnable() { // from class: w17
                        @Override // java.lang.Runnable
                        public final void run() {
                            l47 l47Var = l47.this;
                            long[] jArr = l47Var.b0;
                            ArrayList[] arrayListArr2 = l47Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            TLRPC.StickerSet stickerSet4 = stickerSet3;
                            l47Var.i1(stickerSet4.id, false);
                            stickerSet4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                            arrayList.add(i9, tL_messages_stickerSet6);
                            l47Var.M.k(stickerSet4.id, tL_messages_stickerSet6);
                            l47Var.N.k(stickerSet4.id, tL_messages_stickerSet6);
                            String str = stickerSet4.short_name;
                            if (str != null) {
                                l47Var.R.put(str.toLowerCase(), tL_messages_stickerSet6);
                            }
                            l47Var.X.l(stickerSet4.id);
                            long s2 = l47.s(arrayListArr2[b]);
                            jArr[b] = s2;
                            l47Var.N1(b, l47Var.c0[b], s2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            l47Var.getNotificationCenter().k(v18.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: x17
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            l47.this.k2(context, i, eVar, frameLayout, z, tLObject, stickerSet3, document, i7, false);
                        }
                    };
                    i7 = i7;
                    u41Var.c = runnable3;
                    elbVar.setButton(u41Var);
                    cu6Var2.k(stickerSet3.id, new nd6(u41Var, (byte) 23));
                    if (frameLayout != null) {
                        w41.f(frameLayout, elbVar, 2750).j();
                    } else {
                        w41.g(eVar, elbVar, 2750).j();
                    }
                }
                getNotificationCenter().k(v18.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) cu6Var.f(stickerSet.id);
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
        long s2 = s(arrayListArr[i3]);
        this.b0[i3] = s2;
        int i62 = i3;
        N1(i62, this.c0[i3], s2, arrayListArr[i3]);
        final int i72 = i62;
        cu6 cu6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(v18.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences k() {
        if (this.v1 == null) {
            SharedPreferences l = fr1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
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
                    pj4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int k0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        return isEmpty ? Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size()) : Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void k1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        t2a t2aVar = this.D0;
        ArrayList arrayList = t2aVar.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((s2a) arrayList.get(i)).d && str.equals(((s2a) arrayList.get(i)).b)) {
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
                    if (((s2a) arrayList.get(i3)).d && str.equals(((s2a) arrayList.get(i3)).b)) {
                        ((s2a) arrayList.get(i3)).d = false;
                        ((s2a) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                t2aVar.h();
            }
        }
        if (z2) {
            v18.f(t2aVar.c).k(v18.j5, new Object[0]);
        }
    }

    public final void k2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        tL_inputStickerSetID.id = j;
        if (i == 0) {
            i1(j, true);
            TLRPC.TL_messages_uninstallStickerSet tL_messages_uninstallStickerSet = new TLRPC.TL_messages_uninstallStickerSet();
            tL_messages_uninstallStickerSet.stickerset = tL_inputStickerSetID;
            getConnectionsManager().sendRequest(tL_messages_uninstallStickerSet, new RequestDelegate() { // from class: s27
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    cm.f3(new fj4((Object) l47.this, (Object) stickerSet, (int) i3, (byte) 8));
                }
            });
            return;
        }
        TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
        tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
        tL_messages_installStickerSet.archived = i == 1;
        h1(stickerSet.id, true);
        getConnectionsManager().sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: r27
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                final l47 l47Var = l47.this;
                final TLRPC.StickerSet stickerSet2 = stickerSet;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final TLRPC.Document document2 = document;
                cm.f3(new Runnable() { // from class: x27
                    @Override // java.lang.Runnable
                    public final void run() {
                        l47 l47Var2 = l47.this;
                        cu6 cu6Var = l47Var2.X;
                        TLRPC.StickerSet stickerSet3 = stickerSet2;
                        cu6Var.l(stickerSet3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            l47Var2.D1(eVar3, z3, b3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                        l47Var2.d1(b3, false, false, true, new i37(l47Var2, stickerSet3, (byte) 0));
                        if (tL_error == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            TLRPC.Document document3 = document2;
                            if (frameLayout3 != null) {
                                w41.f(frameLayout3, new elb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                w41.g(eVar3, new elb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            }
                        }
                    }
                });
            }
        });
    }

    public final boolean l(long j) {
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
    public final void l2(int i, long j) {
        TLRPC.Chat M0;
        TLRPC.User X12;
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
                s1b.p(a.b, arrayList);
                if (i3 >= 30) {
                    ffa.c(a.b.getSystemService(ffa.h())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            TLRPC.User user = null;
            if (gl3.B(j)) {
                TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j)));
                if (a1 == null) {
                    return;
                } else {
                    X12 = getMessagesController().X1(Long.valueOf(a1.user_id));
                }
            } else {
                if (!gl3.D(j)) {
                    if (gl3.y(j)) {
                        M0 = getMessagesController().M0(Long.valueOf(-j));
                        if (user == null) {
                            m = i == 0 ? gz2.m(0, user.first_name, user.last_name) : i == i2 ? user.first_name : "";
                        } else if (M0 == null) {
                            return;
                        } else {
                            m = M0.title;
                        }
                        Intent K = i != 0 ? K(j) : J(j);
                        Intent intent = new Intent();
                        intent.putExtra("android.intent.extra.shortcut.INTENT", K);
                        intent.putExtra("android.intent.extra.shortcut.NAME", m);
                        intent.putExtra("duplicate", false);
                        intent.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
                        a.b.sendBroadcast(intent);
                    }
                    return;
                }
                X12 = getMessagesController().X1(Long.valueOf(j));
            }
            user = X12;
            M0 = null;
            if (user == null) {
            }
            if (i != 0) {
            }
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", K);
            intent2.putExtra("android.intent.extra.shortcut.NAME", m);
            intent2.putExtra("duplicate", false);
            intent2.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
            a.b.sendBroadcast(intent2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final ArrayList m(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        cu6 cu6Var = new cu6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            cu6Var.k(user.id, user);
        }
        cu6 cu6Var2 = new cu6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            cu6Var2.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            cm.f3(new o27((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) cu6Var, (Object) cu6Var2, (byte) 0));
            return null;
        }
        cm.f3(new gh((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
            if ((ug7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                i4++;
            }
            cu6 cu6Var3 = cu6Var2;
            int i6 = i4;
            arrayList4.add(new ug7(this.currentAccount, message, cu6Var, cu6Var3, false, i6 < 30));
            i5++;
            cu6Var2 = cu6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_messages_stickerSet m0(final TLRPC.InputStickerSet inputStickerSet, final Integer num, final boolean z, boolean z2, final yvc yvcVar) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        if (inputStickerSet != null) {
            boolean z3 = inputStickerSet instanceof TLRPC.TL_inputStickerSetID;
            if (z3) {
                long j = inputStickerSet.id;
                cu6 cu6Var = this.M;
                if (cu6Var.d(j)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) cu6Var.f(inputStickerSet.id);
                    if (tL_messages_stickerSet != null) {
                        if (!z2 && yvcVar != null) {
                            yvcVar.a(tL_messages_stickerSet);
                        }
                        return tL_messages_stickerSet;
                    }
                    final String y0 = y0(inputStickerSet);
                    HashSet hashSet = this.M0;
                    if (yvcVar != null || !hashSet.contains(y0)) {
                        hashSet.add(y0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: h37
                                public final /* synthetic */ l47 b;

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
                                            final l47 l47Var = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                                            try {
                                                sQLiteCursor = l47Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(inputStickerSet2.id));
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
                                                            pj4.g(th, true);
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
                                                            final String str2 = y0;
                                                            final yvc yvcVar2 = yvcVar;
                                                            final boolean z4 = z;
                                                            cm.f3(new Runnable() { // from class: p37
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet2;
                                                                    boolean z5 = z4;
                                                                    final yvc yvcVar3 = yvcVar2;
                                                                    final String str3 = str2;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final l47 l47Var2 = l47Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = l47Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    l47Var2.P(inputStickerSet3, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet;
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            byte b8 = b6;
                                                                                            yvc yvcVar4 = yvcVar3;
                                                                                            String str4 = str3;
                                                                                            l47 l47Var3 = l47Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar3 != null) {
                                                                                    yvcVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    l47Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    l47Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = l47Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    l47Var2.P(inputStickerSet3, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            yvc yvcVar4 = yvcVar3;
                                                                                            String str4 = str3;
                                                                                            l47 l47Var3 = l47Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar3 != null) {
                                                                                    yvcVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    l47Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    l47Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final String str22 = y0;
                                            final yvc yvcVar22 = yvcVar;
                                            final boolean z42 = z;
                                            cm.f3(new Runnable() { // from class: p37
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet2;
                                                    boolean z5 = z42;
                                                    final yvc yvcVar3 = yvcVar22;
                                                    final String str3 = str22;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final l47 l47Var2 = l47Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = l47Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    l47Var2.P(inputStickerSet3, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            yvc yvcVar4 = yvcVar3;
                                                                            String str4 = str3;
                                                                            l47 l47Var3 = l47Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar3 != null) {
                                                                    yvcVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    l47Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    l47Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = l47Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    l47Var2.P(inputStickerSet3, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            yvc yvcVar4 = yvcVar3;
                                                                            String str4 = str3;
                                                                            l47 l47Var3 = l47Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar3 != null) {
                                                                    yvcVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    l47Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    l47Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final l47 l47Var2 = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet;
                                            try {
                                                sQLiteCursor2 = l47Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", inputStickerSet3.short_name.toLowerCase());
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
                                                                pj4.g(th, true);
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
                                                            final String str3 = y0;
                                                            final yvc yvcVar3 = yvcVar;
                                                            final boolean z5 = z;
                                                            cm.f3(new Runnable() { // from class: p37
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                                    boolean z52 = z5;
                                                                    final yvc yvcVar32 = yvcVar3;
                                                                    final String str32 = str3;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final l47 l47Var22 = l47Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            yvc yvcVar4 = yvcVar32;
                                                                                            String str4 = str32;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar32 != null) {
                                                                                    yvcVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            yvc yvcVar4 = yvcVar32;
                                                                                            String str4 = str32;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar32 != null) {
                                                                                    yvcVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final String str32 = y0;
                                            final yvc yvcVar32 = yvcVar;
                                            final boolean z52 = z;
                                            cm.f3(new Runnable() { // from class: p37
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                    boolean z522 = z52;
                                                    final yvc yvcVar322 = yvcVar32;
                                                    final String str322 = str32;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final l47 l47Var22 = l47Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            yvc yvcVar4 = yvcVar322;
                                                                            String str4 = str322;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar322 != null) {
                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            yvc yvcVar4 = yvcVar322;
                                                                            String str4 = str322;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar322 != null) {
                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                            getMessagesStorage().a.b(new Runnable(this) { // from class: h37
                                public final /* synthetic */ l47 b;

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
                                            final l47 l47Var = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                                            try {
                                                sQLiteCursor = l47Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(inputStickerSet2.id));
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
                                                            pj4.g(th, true);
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
                                                            final String str22 = y0;
                                                            final yvc yvcVar22 = yvcVar;
                                                            final boolean z42 = z;
                                                            cm.f3(new Runnable() { // from class: p37
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet2;
                                                                    boolean z522 = z42;
                                                                    final yvc yvcVar322 = yvcVar22;
                                                                    final String str322 = str22;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final l47 l47Var22 = l47Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            yvc yvcVar4 = yvcVar322;
                                                                                            String str4 = str322;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar322 != null) {
                                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            yvc yvcVar4 = yvcVar322;
                                                                                            String str4 = str322;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar322 != null) {
                                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final String str222 = y0;
                                            final yvc yvcVar222 = yvcVar;
                                            final boolean z422 = z;
                                            cm.f3(new Runnable() { // from class: p37
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet2;
                                                    boolean z522 = z422;
                                                    final yvc yvcVar322 = yvcVar222;
                                                    final String str322 = str222;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final l47 l47Var22 = l47Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            yvc yvcVar4 = yvcVar322;
                                                                            String str4 = str322;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar322 != null) {
                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            yvc yvcVar4 = yvcVar322;
                                                                            String str4 = str322;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar322 != null) {
                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final l47 l47Var2 = this.b;
                                            final TLRPC.InputStickerSet inputStickerSet3 = inputStickerSet;
                                            try {
                                                sQLiteCursor2 = l47Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", inputStickerSet3.short_name.toLowerCase());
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
                                                                pj4.g(th, true);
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
                                                            final String str32 = y0;
                                                            final yvc yvcVar32 = yvcVar;
                                                            final boolean z52 = z;
                                                            cm.f3(new Runnable() { // from class: p37
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                                    boolean z522 = z52;
                                                                    final yvc yvcVar322 = yvcVar32;
                                                                    final String str322 = str32;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final l47 l47Var22 = l47Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            yvc yvcVar4 = yvcVar322;
                                                                                            String str4 = str322;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar322 != null) {
                                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = l47Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                                        @Override // rvc
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            yvc yvcVar4 = yvcVar322;
                                                                                            String str4 = str322;
                                                                                            l47 l47Var3 = l47Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    l47Var3.M0.remove(str4);
                                                                                                    if (yvcVar4 != null) {
                                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (yvcVar322 != null) {
                                                                                    yvcVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final String str322 = y0;
                                            final yvc yvcVar322 = yvcVar;
                                            final boolean z522 = z;
                                            cm.f3(new Runnable() { // from class: p37
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    TLRPC.InputStickerSet inputStickerSet32 = inputStickerSet3;
                                                    boolean z5222 = z522;
                                                    final yvc yvcVar3222 = yvcVar322;
                                                    final String str3222 = str322;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final l47 l47Var22 = l47Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            yvc yvcVar4 = yvcVar3222;
                                                                            String str4 = str3222;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar3222 != null) {
                                                                    yvcVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    l47Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = l47Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    l47Var22.P(inputStickerSet32, new rvc() { // from class: l17
                                                                        @Override // rvc
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            yvc yvcVar4 = yvcVar3222;
                                                                            String str4 = str3222;
                                                                            l47 l47Var3 = l47Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    l47Var3.M0.remove(str4);
                                                                                    if (yvcVar4 != null) {
                                                                                        yvcVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        l47Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        l47Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        l47Var3.Y1(tL_messages_stickerSet7);
                                                                                        l47Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (yvcVar3222 != null) {
                                                                    yvcVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    l47Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    l47Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                l47Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                            hashSet.remove(y0);
                            return null;
                        }
                        P(inputStickerSet, new kw0((Object) this, y0, (Object) yvcVar, (Object) inputStickerSet, (byte) 12));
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

    public final void m1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !fk6.e(8200) || this.currentAccount != ztc.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList2.get(i);
            n1(qy5.b(tL_availableReaction.activate_animation), 0);
            n1(qy5.b(tL_availableReaction.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            n1(qy5.b(((TLRPC.TL_availableReaction) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void m2(long j, TL_update.TL_updateBotCommands tL_updateBotCommands) {
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.B1.get(tL_updateBotCommands.bot_id + "_" + j);
        if (botInfo != null) {
            botInfo.commands = tL_updateBotCommands.commands;
            getNotificationCenter().k(v18.F0, botInfo, 0);
        }
        getMessagesStorage().a.b(new xn6((Object) this, (Object) tL_updateBotCommands, j, (byte) 2));
    }

    public final void n(ArrayList arrayList, cu6 cu6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        cu6 cu6Var2 = new cu6();
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.User user = (TLRPC.User) arrayList2.get(i);
            cu6Var2.k(user.id, user);
        }
        cu6 cu6Var3 = new cu6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i3);
            cu6Var3.k(chat.id, chat);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new ug7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), cu6Var2, cu6Var3, false, false));
        }
        cm.f3(new pu0(this, arrayList2, z, arrayList3, arrayList4, cu6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet n0(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        return m0(inputStickerSet, null, z, false, null);
    }

    public final void n1(qy5 qy5Var, int i) {
        getFileLoader().X(qy5Var, null, null, i, 11);
    }

    public final void n2() {
        ug7 ug7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            ug7 ug7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            ug7 ug7Var3 = (ug7) arrayList3.get(i);
            if ((!ug7Var3.E2() || ug7Var3.T2) && !hashSet.contains(Integer.valueOf(ug7Var3.f1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((ug7) arrayList2.get(i3)).f1() == ug7Var3.f1()) {
                        ug7Var2 = (ug7) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (ug7Var2 != null) {
                    ug7Var3.N(ug7Var2);
                    ug7Var3.z0 = ug7Var2.z0;
                    ug7Var3.y0 = ug7Var2.y0;
                }
                ug7Var3.o2 = true;
                arrayList.add(ug7Var3);
                hashSet.add(Integer.valueOf(ug7Var3.f1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            ug7 ug7Var4 = (ug7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(ug7Var4.f1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        ug7Var = null;
                        break;
                    } else {
                        if (((ug7) arrayList2.get(i5)).f1() == ug7Var4.f1()) {
                            ug7Var = (ug7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (ug7Var != null) {
                    ug7Var4.N(ug7Var);
                    ug7Var4.z0 = ug7Var.z0;
                    ug7Var4.y0 = ug7Var.y0;
                }
                ug7Var4.o2 = true;
                arrayList.add(ug7Var4);
                hashSet.add(Integer.valueOf(ug7Var4.f1()));
            }
        }
    }

    public final void o() {
        int h = s1b.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (hwa.r.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((TLRPC.TL_topPeer) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new w37((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet o0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void o2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new v2a(str, this.currentAccount));
        t2a t2aVar = this.D0;
        t2aVar.getClass();
        s2a s2aVar = new s2a();
        s2aVar.b = str;
        int i = t2aVar.d;
        t2aVar.d = i + 1;
        s2aVar.c = i;
        s2aVar.d = true;
        t2aVar.e.add(s2aVar);
    }

    public final TLRPC.TL_messages_stickerSet p0(long j) {
        return (TLRPC.TL_messages_stickerSet) this.M.f(j);
    }

    public final void p1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().X(qy5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void p2(TLRPC.Message message) {
        q2(message, false);
    }

    public final long q(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((TLRPC.StickerSetCovered) arrayList.get(i)).set;
                if (!stickerSet.archived) {
                    j = r(j, stickerSet.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(stickerSet.id))) {
                        j = r(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final TLRPC.TL_messages_stickerSet q0(String str) {
        if (str == null) {
            return null;
        }
        return (TLRPC.TL_messages_stickerSet) this.R.get(str.toLowerCase());
    }

    public final void q1() {
        boolean z = this.G0;
        byte b = 3;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
            tL_messages_getStickers.emoticon = m14.c("⭐").concat(m14.c("⭐"));
            tL_messages_getStickers.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getStickers, new h17(this, b));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (ug7.b4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.c0(qy5.b(document), null, null, "webp", null, 1);
                py5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.a0(qy5.d(ug7.G1(document), document), null, null, null, "tgs", null, 1);
                py5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void q2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document G0 = ug7.G0(message);
            String str = null;
            if (G0 != null) {
                int i = 0;
                while (true) {
                    if (i >= G0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = G0.attributes.get(i);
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
                    cm.f3(new qs6((Object) this, (Object) message, (Object) str, (byte) 6));
                    return;
                } else {
                    r2(message, str);
                    return;
                }
            }
            int size = tL_messages_stickerSet.documents.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                if (document.id == G0.id && document.dc_id == G0.dc_id) {
                    message.stickerVerified = 1;
                    return;
                }
            }
        }
    }

    public final void r1(TLRPC.StickerSetCovered stickerSetCovered) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize x;
        if (stickerSetCovered == null || (stickerSet = stickerSetCovered.set) == null || (x = kj4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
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
        qy5 k = qy5.k(x, document, stickerSetCovered.set.thumb_version);
        if (k != null) {
            getFileLoader().X(k, stickerSetCovered, k.p == 1 ? "tgs" : "webp", 3, 1);
        }
    }

    public final void r2(TLRPC.Message message, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(message);
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = ug7.k1(message);
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new c27(this, str, (byte) 0));
    }

    public final String s0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        cu6[] cu6VarArr = this.x0;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) cu6VarArr[0].f(j);
        if (stickerSetCovered != null) {
            return stickerSetCovered.set.short_name;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) cu6VarArr[1].f(j);
        if (stickerSetCovered2 != null) {
            return stickerSetCovered2.set.short_name;
        }
        return null;
    }

    public final void s1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize x;
        ArrayList<TLRPC.Document> arrayList;
        qy5 k;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || (x = kj4.x(stickerSet.thumbs, 90, false, null, false)) == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty() || (k = qy5.k(x, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().X(k, tL_messages_stickerSet, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList t0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void t1(int i, TLRPC.TL_messages_allStickers tL_messages_allStickers, Runnable runnable) {
        final cu6 cu6Var;
        final TLRPC.TL_messages_allStickers tL_messages_allStickers2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (tL_messages_allStickers.sets.isEmpty()) {
            B1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, runnable);
            return;
        }
        l47 l47Var = this;
        int i4 = i;
        cu6 cu6Var2 = new cu6();
        int i5 = 0;
        while (i5 < tL_messages_allStickers.sets.size()) {
            final TLRPC.StickerSet stickerSet = tL_messages_allStickers.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) l47Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    cu6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (cu6Var2.m() == tL_messages_allStickers.sets.size()) {
                        l47Var.B1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    }
                    cu6Var = cu6Var2;
                    tL_messages_allStickers2 = tL_messages_allStickers;
                    i3 = i5;
                    i5 = i3 + 1;
                    cu6Var2 = cu6Var;
                    tL_messages_allStickers = tL_messages_allStickers2;
                }
            }
            arrayList.add(null);
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_messages_getStickerSet.stickerset = tL_inputStickerSetID;
            tL_inputStickerSetID.id = stickerSet.id;
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = l47Var.getConnectionsManager();
            final int i6 = i4;
            final l47 l47Var2 = l47Var;
            cu6Var = cu6Var2;
            tL_messages_allStickers2 = tL_messages_allStickers;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: y37
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    cm.f3(new pq3(l47.this, tLObject, arrayList, i3, cu6Var, stickerSet, tL_messages_allStickers2, i6));
                }
            };
            l47Var = l47Var2;
            i4 = i6;
            connectionsManager.sendRequest(tL_messages_getStickerSet, requestDelegate);
            i5 = i3 + 1;
            cu6Var2 = cu6Var;
            tL_messages_allStickers = tL_messages_allStickers2;
        }
        runnable.run();
    }

    public final boolean u() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void u1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        cm.f3(new b27(this, str, (byte) 5));
        Utilities.d.b(new n37(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void v0(long j) {
        w0(j, true);
    }

    public final void v1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        cm.f3(new l37(this, z, (byte) 0));
        Utilities.d.b(new Runnable() { // from class: m37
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
                l47 l47Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                l47 l47Var2 = l47.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    l47Var = l47Var2;
                    cm.g3(new m81(l47Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    l47Var = l47Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    l47 l47Var3 = l47Var;
                    cm.f3(new a27(l47Var3, z4, i4, objArr == true ? 1 : 0));
                    l47Var3.K1(z4, null, null, i4, 0L, z9);
                    return;
                }
                l47 l47Var4 = l47Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final cu6 cu6Var = new cu6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i5);
                        arrayList4.add(stickerSetCovered);
                        cu6Var.k(stickerSetCovered.set.id, stickerSetCovered);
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
                        l47Var4.K1(z5, arrayList4, arrayList5, i3, j4, z6);
                        l47Var4 = l47Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final l47 l47Var5 = l47Var4;
                    cm.f3(new Runnable() { // from class: z17
                        @Override // java.lang.Runnable
                        public final void run() {
                            l47 l47Var6 = l47.this;
                            ArrayList[] arrayListArr = l47Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            l47Var6.x0[z12 ? 1 : 0] = cu6Var;
                            l47Var6.w0[z12 ? 1 : 0] = arrayList4;
                            l47Var6.t0[z12 ? 1 : 0] = j6;
                            l47Var6.u0[z12 ? 1 : 0] = i6;
                            l47Var6.v0 = z10;
                            l47Var6.c1(z12 ? 6 : 3, true, false);
                            l47Var6.getNotificationCenter().k(z12 ? v18.C0 : v18.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
        });
    }

    public final void w(boolean z) {
        byte b = 0;
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Y0(false, true, false, 2);
        Y0(false, true, false, 3);
        Y0(false, false, true, 7);
        z();
        y();
        C();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            H0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            U0(true);
        }
        B();
        E();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiGenericAnimations();
            getConnectionsManager().sendRequest(tL_messages_getStickerSet, new h17(this, b));
        }
        getMessagesController().E0();
    }

    public final void w0(long j, boolean z) {
        TLRPC.TL_topPeer tL_topPeer;
        if (getUserConfig().Z) {
            ztc userConfig = getUserConfig();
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
            Collections.sort(arrayList, new al6((byte) 5));
            if (arrayList.size() > 20) {
                nk4.v(1, arrayList);
            }
            getMessagesStorage().a.b(new c37(this, j, z ? 3 : 1, tL_topPeer.rating));
            getNotificationCenter().k(z ? v18.W0 : v18.V0, new Object[0]);
        }
    }

    public final void w1(final TLRPC.messages_Messages messages_messages, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        if (g31.a) {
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
            xv2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            xv2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            xv2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            pj4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = messages_messages.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (messages_messages.messages.size() <= 1 && i4 != 0)) && !gl3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            Q0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                py5.T(messages_messages.messages);
                getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                getMessagesStorage().a.b(new w27(this, i4, messages_messages.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: a47
                @Override // java.lang.Runnable
                public final void run() {
                    TLRPC.messages_Messages messages_messages2;
                    l47 l47Var;
                    cu6 cu6Var = new cu6();
                    int i13 = 0;
                    while (true) {
                        messages_messages2 = messages_messages;
                        if (i13 >= messages_messages2.users.size()) {
                            break;
                        }
                        TLRPC.User user = messages_messages2.users.get(i13);
                        cu6Var.k(user.id, user);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = messages_messages2.messages.size();
                        l47Var = l47.this;
                        if (i14 >= size2) {
                            break;
                        }
                        ug7 ug7Var = new ug7(l47Var.currentAccount, messages_messages2.messages.get(i14), cu6Var, (cu6) null, true, false);
                        ug7Var.Q();
                        arrayList3.add(ug7Var);
                        i14++;
                    }
                    l47Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    i27 i27Var = new i27(l47Var, messages_messages2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (l47Var.getMessagesController().o4.v(j5)) {
                        l47Var.getMessagesStorage().a.b(new qs6(l47Var, arrayList3, i27Var, (byte) 7));
                    } else {
                        i27Var.run();
                    }
                }
            });
        }
    }

    public final void x() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            TLRPC.TL_messages_stickerSet q0 = q0(str);
            if (q0 == null) {
                q0 = o0(str);
            }
            if (q0 == null) {
                d0(this.currentAccount).e1(str, false, true);
            }
        }
        if (this.s0 || System.currentTimeMillis() - getUserConfig().m0 < 86400000) {
            return;
        }
        this.s0 = true;
        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
        tL_messages_getStickerSet.stickerset = new TLRPC.TL_inputStickerSetEmojiDefaultTopicIcons();
        getConnectionsManager().sendRequest(tL_messages_getStickerSet, new h17(this, (byte) 6));
    }

    public final void x0(long j) {
        TLRPC.User X12;
        if (!getUserConfig().Z || !gl3.D(j) || (X12 = getMessagesController().X1(Long.valueOf(j))) == null || X12.bot || X12.self) {
            return;
        }
        getMessagesStorage().a.b(new l27(this, j, (byte) 2));
    }

    public final void x1(TLRPC.TL_attachMenuBots tL_attachMenuBots, long j, int i, boolean z) {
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
            getMessagesController().k4(tL_attachMenuBots.users, z);
            cm.f3(new k17(this, b));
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
            getMessagesStorage().a.b(new zj7((Object) this, (Object) tL_attachMenuBots, j, i, (byte) 7));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            H0(false, true, null);
        }
    }

    public final void y() {
        if (this.A0[1]) {
            return;
        }
        if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
            N0(true, true);
        }
    }

    public final void y1(TLRPC.TL_help_premiumPromo tL_help_premiumPromo, int i, boolean z) {
        if (tL_help_premiumPromo != null) {
            this.H = tL_help_premiumPromo;
            this.J = i;
            getMessagesController().k4(tL_help_premiumPromo.users, z);
            cm.f3(new k17(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new rh5((Object) this, (Object) tL_help_premiumPromo, i, (byte) 8));
            }
            this.I = false;
        } else if (tL_help_premiumPromo == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            U0(false);
        } else {
            this.I = false;
        }
    }

    public final void z() {
        if (this.A0[0]) {
            return;
        }
        if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
            N0(false, true);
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
    public final void z0(long j, int i, wv0 wv0Var) {
        Intent K;
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X12;
        String m;
        TLRPC.FileLocation fileLocation;
        String M02;
        String str;
        boolean z;
        TLRPC.FileLocation fileLocation2;
        Bitmap bitmap;
        int i3;
        PendingIntent pendingIntent;
        boolean z2 = true;
        if (i == 0) {
            try {
                K = K(j);
            } catch (Exception e) {
                e = e;
                pj4.g(e, z2);
                return;
            }
        } else {
            try {
                K = J(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                pj4.g(e, z2);
                return;
            }
        }
        Intent intent = K;
        if (intent == null) {
            if (wv0Var != null) {
                wv0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (gl3.B(j)) {
            TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j)));
            if (a1 == null) {
                if (wv0Var != null) {
                    wv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            X12 = getMessagesController().X1(Long.valueOf(a1.user_id));
        } else if (gl3.D(j)) {
            X12 = getMessagesController().X1(Long.valueOf(j));
        } else {
            if (!gl3.y(j)) {
                if (wv0Var != null) {
                    wv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            M0 = getMessagesController().M0(Long.valueOf(-j));
            user = null;
            if (user != null) {
                if (M0 == null) {
                    if (wv0Var != null) {
                        wv0Var.a(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                m = M0.title;
                TLRPC.ChatPhoto chatPhoto = M0.photo;
                if (chatPhoto != null) {
                    fileLocation = chatPhoto.photo_small;
                    TLRPC.FileLocation fileLocation3 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation3;
                }
                str = m;
                fileLocation2 = null;
            } else if (i == i2) {
                m = muc.r(ep7.s1(this.currentAccount).X1(Long.valueOf(j)));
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
                if (muc.B(user)) {
                    M02 = on6.M0(2131745870, null);
                } else if (muc.D(user)) {
                    M02 = on6.M0(2131745505, null);
                } else {
                    m = gz2.m(0, user.first_name, user.last_name);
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
                str = M02;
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
                            } else if (!dg2.T(M0) || M0.megagroup) {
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
                        n1b n1bVar = new n1b();
                        n1bVar.a = context;
                        n1bVar.b = str2 + j;
                        n1bVar.e = str;
                        n1bVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            n1bVar.h = IconCompat.c(bitmap);
                        } else if (user != null) {
                            if (user.bot) {
                                n1bVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                n1bVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!dg2.T(M0) || M0.megagroup) {
                            n1bVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            n1bVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (wv0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, wv0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(n1bVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = n1bVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        s1b.s(context2, n1bVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(kj4.L(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        pj4.g(th2, z2);
                        if (Build.VERSION.SDK_INT >= 26) {
                        }
                    }
                }
                if (!z || bitmap != null) {
                    int M = cm.M(58.0f);
                    Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    Canvas canvas = new Canvas(createBitmap);
                    if (z) {
                        ld0 ld0Var = new ld0(0, user);
                        if (muc.B(user)) {
                            ld0Var.f(12);
                        } else {
                            ld0Var.f(1);
                        }
                        ld0Var.setBounds(0, 0, M, M);
                        ld0Var.draw(canvas);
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
                    int M2 = cm.M(15.0f);
                    int i4 = i3 - M2;
                    int M3 = i4 - cm.M(2.0f);
                    int M4 = i4 - cm.M(2.0f);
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
            int M5 = cm.M(58.0f);
            Bitmap createBitmap2 = Bitmap.createBitmap(M5, M5, Bitmap.Config.ARGB_8888);
            createBitmap2.eraseColor(0);
            Canvas canvas2 = new Canvas(createBitmap2);
            if (z) {
            }
            Drawable drawable2 = a.b.getResources().getDrawable(R.drawable.book_logo);
            int M22 = cm.M(15.0f);
            int i42 = i3 - M22;
            int M32 = i42 - cm.M(2.0f);
            int M42 = i42 - cm.M(2.0f);
            drawable2.setBounds(M32, M42, M32 + M22, M22 + M42);
            drawable2.draw(canvas2);
            canvas2.setBitmap(null);
            bitmap = createBitmap2;
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }
        user = X12;
        M0 = null;
        if (user != null) {
        }
        z = false;
        if (z) {
        }
        if (!z) {
        }
        int M52 = cm.M(58.0f);
        Bitmap createBitmap22 = Bitmap.createBitmap(M52, M52, Bitmap.Config.ARGB_8888);
        createBitmap22.eraseColor(0);
        Canvas canvas22 = new Canvas(createBitmap22);
        if (z) {
        }
        Drawable drawable22 = a.b.getResources().getDrawable(R.drawable.book_logo);
        int M222 = cm.M(15.0f);
        int i422 = i3 - M222;
        int M322 = i422 - cm.M(2.0f);
        int M422 = i422 - cm.M(2.0f);
        drawable22.setBounds(M322, M422, M322 + M222, M222 + M422);
        drawable22.draw(canvas22);
        canvas22.setBitmap(null);
        bitmap = createBitmap22;
        if (Build.VERSION.SDK_INT >= 26) {
        }
    }

    public final void z1(int i, int i3, ArrayList arrayList, boolean z) {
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
            cm.f3(new k17(this, (byte) 8));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new v17(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            V0(false, Integer.valueOf(i));
        }
    }
}
