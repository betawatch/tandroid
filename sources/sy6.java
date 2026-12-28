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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sy6 extends ph0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile sy6[] c2 = new sy6[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final uf6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final xo6 C1;
    public final uu9 D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final xo6 E1;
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
    public final xo6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final xo6 M;
    public final HashSet M0;
    public boolean M1;
    public final xo6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public jzb P1;
    public final xo6 Q;
    public int Q0;
    public jzb Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public jzb R1;
    public TLRPC.TL_messages_stickerSet S;
    public long S0;
    public jzb S1;
    public TLRPC.TL_messages_stickerSet T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public id9 U0;
    public final xo6 U1;
    public final xo6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final xo6 X;
    public qzc X0;
    public final Runnable[] Y;
    public tub Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public wpb b;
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
    public xo6 g0;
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
    public final xo6 t1;
    public final int[] u0;
    public final xo6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final xo6 w1;
    public int x;
    public final xo6[] x0;
    public final xo6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final xo6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new uf6((byte) 6);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public sy6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        this.b = new wpb();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        boolean z2 = false;
        byte b = 1;
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new xo6[]{new xo6(), new xo6(), new xo6(), new xo6(), new xo6(), new xo6()};
        this.M = new xo6();
        this.N = new xo6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new xo6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new xo6();
        this.W = new HashSet();
        this.X = new xo6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new xo6();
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
        this.x0 = new xo6[]{new xo6(), new xo6()};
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
        this.t1 = new xo6();
        this.u1 = new xo6();
        this.w1 = new xo6();
        this.x1 = new xo6();
        this.y1 = new xo6();
        this.B1 = new HashMap();
        this.C1 = new xo6();
        this.D1 = new HashMap();
        this.E1 = new xo6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new xo6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = mq1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.B(key).longValue();
                serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (key.startsWith("r_")) {
                z = false;
            } else {
                z = key.startsWith("rt_");
                if (!z) {
                    myb TLdeserialize = myb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        xo6 xo6Var = (xo6) this.x1.f(longValue);
                        if (xo6Var == null) {
                            xo6Var = new xo6();
                            this.x1.k(longValue, xo6Var);
                        }
                        xo6Var.k(key.startsWith("t_") ? Utilities.B(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                TLdeserialize2.readAttachPath(serializedData, getUserConfig().n);
                xo6 xo6Var2 = (xo6) this.y1.f(longValue);
                if (xo6Var2 == null) {
                    xo6Var2 = new xo6();
                    this.y1.k(longValue, xo6Var2);
                }
                xo6Var2.k(z ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new gx6(this, arrayList, b));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = mq1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new gg2(x24.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.w(l2.getString("theme_" + i4, "")));
            try {
                x24 c = x24.c(this.currentAccount, TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new gg2(c));
                }
                sg2.s.b(new zx4(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new uu9(this.currentAccount);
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

    public static boolean B0(q1c q1cVar) {
        if (q1cVar != null) {
            return q1cVar.tone == null && TextUtils.isEmpty(q1cVar.to_lang) && !q1cVar.emojify;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String n = ss6.n(j, i == 0 ? "sdid_" : "bdid_");
            List l = asa.l(a.b);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((vra) l.get(i3)).b.equals(n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, she sheVar, she sheVar2, boolean z) {
        she sheVar3 = new she(sheVar);
        if (sheVar2 != null) {
            if (z) {
                sheVar3.c(sheVar2);
            } else {
                sheVar3.a = sheVar2.a;
                sheVar3.d = sheVar2.d;
            }
        }
        if (characterStyle instanceof the) {
            return new the(sheVar3, 0);
        }
        if (characterStyle instanceof j3f) {
            return new j3f(((j3f) characterStyle).getURL(), sheVar3);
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
            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof ycc)) {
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
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(TLRPC.Reaction.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    tg4.g(th, true);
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
            for (nn nnVar : (nn[]) spannable.getSpans(0, spannable.length(), nn.class)) {
                if (nnVar != null) {
                    spannable.removeSpan(nnVar);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i3 = messageEntity.offset;
                    int i4 = messageEntity.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(tL_messageEntityCustomEmoji.document != null ? new nn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new nn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static f8c c0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return null;
        }
        f8c f8cVar = new f8c();
        f8cVar.id = stickerSet.id;
        f8cVar.access_hash = stickerSet.access_hash;
        return f8cVar;
    }

    public static TLRPC.TL_inputStickerSetItem d0(TLRPC.Document document, String str) {
        TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
        i3c i3cVar = new i3c((byte) 0);
        tL_inputStickerSetItem.document = i3cVar;
        i3cVar.id = document.id;
        i3cVar.access_hash = document.access_hash;
        i3cVar.file_reference = document.file_reference;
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

    public static sy6 e0(int i) {
        sy6 sy6Var;
        sy6 sy6Var2 = c2[i];
        if (sy6Var2 != null) {
            return sy6Var2;
        }
        synchronized (d2) {
            sy6Var = c2[i];
            if (sy6Var == null) {
                sy6[] sy6VarArr = c2;
                sy6 sy6Var3 = new sy6(i);
                sy6VarArr[i] = sy6Var3;
                sy6Var = sy6Var3;
            }
        }
        return sy6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(the theVar, int i, int i3, Spannable spannable, boolean z) {
        she sheVar;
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
                    she sheVar2 = theVar != null ? theVar.b : new she();
                    if (characterStyle instanceof the) {
                        sheVar = ((the) characterStyle).b;
                    } else if (characterStyle instanceof j3f) {
                        sheVar = ((j3f) characterStyle).a;
                        if (sheVar == null) {
                            sheVar = new she();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (sheVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(M(characterStyle, sheVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (theVar != null) {
                                    spannable.setSpan(M(characterStyle, sheVar, sheVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(M(characterStyle, sheVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (theVar != null) {
                                            spannable.setSpan(M(characterStyle, sheVar, sheVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(M(characterStyle, sheVar, sheVar2, z), spanStart, spanEnd, 33);
                            if (theVar != null) {
                                spannable.setSpan(new the(new she(sheVar2), i7), spanEnd, i6, 33);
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
            if (theVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(theVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public static void g(xa7 xa7Var, Spannable spannable) {
        j(xa7Var.k.entities, xa7Var.v, spannable, -1);
    }

    public static void h(myb mybVar, SpannableString spannableString) {
        j(mybVar.entities, mybVar.message, spannableString, yv7.m4);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        j(arrayList, charSequence, spannable, -1);
    }

    public static int i0(TLRPC.Message message) {
        if (message == null) {
            return -1;
        }
        TLRPC.MessageMedia s1 = xa7.s1(message);
        if (s1 instanceof TLRPC.TL_messageMediaPoll) {
            return 8;
        }
        if (s1 instanceof TLRPC.TL_messageMediaPhoto) {
            return 0;
        }
        if (!(s1 instanceof TLRPC.TL_messageMediaDocument)) {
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
        TLRPC.Document document = s1.document;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (the theVar : (the[]) spannable.getSpans(0, spannable.length(), the.class)) {
            spannable.removeSpan(theVar);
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
                Collections.sort(arrayList3, new uf6((byte) 11));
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
                            she sheVar = new she();
                            int i13 = messageEntity2.offset;
                            sheVar.b = i13;
                            sheVar.c = Math.min(messageEntity2.length, charSequence.length() - sheVar.b) + i13;
                            if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                                i7 = 256;
                                sheVar.a = 256;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                                i7 = 8;
                                sheVar.a = 8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                                i7 = 16;
                                sheVar.a = 16;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                                sheVar.a = i8;
                                i7 = i8;
                            } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                                i7 = 2;
                                sheVar.a = 2;
                            } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                                i7 = 4;
                                sheVar.a = 4;
                            } else {
                                if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                    sheVar.a = 64;
                                    sheVar.d = messageEntity2;
                                } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    sheVar.a = 64;
                                    sheVar.d = messageEntity2;
                                } else {
                                    i7 = 128;
                                    sheVar.a = 128;
                                    sheVar.d = messageEntity2;
                                }
                                i7 = 64;
                            }
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                                i7 |= 1024;
                                sheVar.a = i7;
                            }
                            sheVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (sheVar.b < sheVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(sheVar);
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
                                    she sheVar2 = (she) arrayList4.get(i14);
                                    int i15 = sheVar.b;
                                    i3 = i8;
                                    int i16 = sheVar2.b;
                                    if (i15 > i16) {
                                        int i17 = sheVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (sheVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            she sheVar3 = new she(sheVar);
                                            sheVar3.c(sheVar2);
                                            sheVar3.c = sheVar2.c;
                                            i14++;
                                            arrayList4.add(i14, sheVar3);
                                            size3++;
                                            int i18 = sheVar.b;
                                            sheVar.b = sheVar2.c;
                                            sheVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            she sheVar4 = new she(sheVar);
                                            sheVar4.c(sheVar2);
                                            arrayList4.add(i14 + 1, sheVar4);
                                            she sheVar5 = new she(sheVar2);
                                            sheVar5.b = sheVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, sheVar5);
                                            size3 += 2;
                                            int i182 = sheVar.b;
                                            sheVar.b = sheVar2.c;
                                            sheVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = sheVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = sheVar2.c;
                                            if (i19 == i20) {
                                                sheVar2.c(sheVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                she sheVar6 = new she(sheVar);
                                                sheVar6.b = sheVar2.c;
                                                i14++;
                                                arrayList4.add(i14, sheVar6);
                                                size3++;
                                                sheVar2.c(sheVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                she sheVar7 = new she(sheVar2);
                                                sheVar7.c(sheVar);
                                                sheVar7.c = sheVar.c;
                                                i14++;
                                                arrayList4.add(i14, sheVar7);
                                                size3++;
                                                sheVar2.b = sheVar.c;
                                            }
                                            sheVar.c = i16;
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
                            she sheVar8 = (she) arrayList4.get(i21);
                            int i22 = sheVar8.b;
                            if (i22 >= 0 && i22 < (i4 = sheVar8.c) && i4 <= charSequence.length()) {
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
            she sheVar9 = (she) v0.get(i23);
            f(new the(sheVar9, 0), sheVar9.b, sheVar9.c, spannable, i3);
        }
    }

    public static boolean k(q1c q1cVar, q1c q1cVar2) {
        return (B0(q1cVar) || B0(q1cVar2)) ? B0(q1cVar) == B0(q1cVar2) : q1cVar.emojify == q1cVar2.emojify && TextUtils.equals(q1cVar.to_lang, q1cVar2.to_lang) && ozh.a(q1cVar.tone, q1cVar2.tone);
    }

    public static qpb m0(ppb ppbVar) {
        ArrayList<qpb> arrayList = ppbVar.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qpb qpbVar = arrayList.get(i);
            i++;
            qpb qpbVar2 = qpbVar;
            if (qpbVar2.name.equals("default_static")) {
                return qpbVar2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, f05 f05Var) {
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
                        if (nm.D1(start, end, i5, messageEntity2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress)) {
                            int i6 = messageEntity2.offset + messageEntity2.length;
                            if (!nm.D1(matcher.start() - i3, matcher.start(1) - i3, messageEntity2.offset, i6)) {
                                if (!nm.D1(matcher.end(1) - i3, matcher.end() - i3, messageEntity2.offset, i6)) {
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
                TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) f05Var.k(null);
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

    public static void p1(ImageReceiver imageReceiver, yt5 yt5Var, String str) {
        if (crh.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.b0(yt5Var, str, null, null, 0, 11);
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
                x7c x7cVar = documentAttribute.stickerset;
                if (x7cVar instanceof f8c) {
                    return x7cVar.id;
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
        if (!z || (!((xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) || xa7.Y4(message) || xa7.G3(message)) || xa7.s1(message).ttl_seconds == 0 || xa7.s1(message).ttl_seconds > 60)) {
            return (z || !(message instanceof TLRPC.TL_message) || (!((xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (xa7.s1(message) instanceof TLRPC.TL_messageMediaDocument)) || xa7.s1(message).ttl_seconds == 0)) && i0(message) != -1;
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
            Collections.sort(arrayList3, new uf6((byte) 10));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList3.get(i8);
                if (messageEntity2.length > 0 && (i3 = messageEntity2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = messageEntity2.offset;
                    int min = Math.min(messageEntity2.length, charSequence.length() - i9) + i9;
                    if (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        she sheVar = new she();
                        sheVar.b = i9;
                        sheVar.c = min;
                        if (messageEntity2 instanceof TLRPC.TL_messageEntitySpoiler) {
                            i4 = 256;
                            sheVar.a = 256;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityStrike) {
                            i4 = 8;
                            sheVar.a = 8;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUnderline) {
                            i4 = 16;
                            sheVar.a = 16;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBold) {
                            sheVar.a = 1;
                            i4 = 1;
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityItalic) {
                            i4 = 2;
                            sheVar.a = 2;
                        } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre)) {
                            i4 = 4;
                            sheVar.a = 4;
                        } else {
                            if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                                sheVar.a = 64;
                                sheVar.d = messageEntity2;
                            } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                sheVar.a = 64;
                                sheVar.d = messageEntity2;
                            } else {
                                i4 = 128;
                                sheVar.a = 128;
                                sheVar.d = messageEntity2;
                            }
                            i4 = 64;
                        }
                        if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            i4 |= 1024;
                            sheVar.a = i4;
                        }
                        sheVar.a = i4 & i;
                        arrayList4.add(sheVar);
                        int i10 = i7 + 1;
                        iArr[i7] = i9;
                        i7 += 2;
                        iArr[i10] = min;
                    }
                }
            }
            if (i7 != 0) {
                Arrays.sort(iArr, 0, i7);
                int i11 = 0;
                loop2: while (i11 < i7) {
                    int i12 = iArr[i11];
                    while (i11 < i7) {
                        int i13 = iArr[i11];
                        if (i13 == i12) {
                            i11++;
                        } else {
                            int size3 = arrayList4.size();
                            she sheVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                she sheVar3 = (she) arrayList4.get(i15);
                                if (sheVar3.b <= i12 && sheVar3.c >= i13) {
                                    if (sheVar2 == null) {
                                        sheVar2 = new she();
                                        sheVar2.b = i12;
                                        sheVar2.c = i13;
                                    }
                                    sheVar2.a |= sheVar3.a;
                                    TLRPC.MessageEntity messageEntity3 = sheVar3.d;
                                    if (messageEntity3 != null && (sheVar2.d == null || sheVar3.b > i14)) {
                                        sheVar2.d = messageEntity3;
                                        i14 = sheVar3.b;
                                    }
                                }
                            }
                            if (sheVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    she sheVar4 = (she) h50.g(1, arrayList2);
                                    if (sheVar4.c == sheVar2.b && sheVar4.a == sheVar2.a && sheVar4.d == sheVar2.d) {
                                        sheVar4.c = sheVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(sheVar2);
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

    public static boolean w(ppb ppbVar, TLObject tLObject) {
        qzc qzcVar = tLObject instanceof qzc ? (qzc) tLObject : null;
        tub tubVar = tLObject instanceof tub ? (tub) tLObject : null;
        ArrayList<ypb> arrayList = ppbVar.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ypb ypbVar = arrayList.get(i);
            i++;
            ypb ypbVar2 = ypbVar;
            if (ypbVar2 == ypb.e && qzcVar != null && qzcVar.bot && qzcVar.id == ppbVar.bot_id) {
                return true;
            }
            if (ypbVar2 == ypb.a && qzcVar != null && qzcVar.bot && qzcVar.id != ppbVar.bot_id) {
                return true;
            }
            if (ypbVar2 == ypb.d && qzcVar != null && !qzcVar.bot) {
                return true;
            }
            if (ypbVar2 == ypb.c && tubVar != null && !pe2.V(tubVar)) {
                return true;
            }
            if (ypbVar2 == ypb.b && tubVar != null && pe2.V(tubVar)) {
                return true;
            }
        }
        return false;
    }

    public static String z0(x7c x7cVar) {
        if (x7cVar instanceof f8c) {
            return "id" + x7cVar.id + "access_hash" + x7cVar.access_hash;
        }
        if (x7cVar instanceof h8c) {
            return "short" + x7cVar.short_name;
        }
        if (x7cVar instanceof e8c) {
            return "empty";
        }
        if (x7cVar instanceof y7c) {
            return "animatedEmoji";
        }
        if (x7cVar instanceof d8c) {
            return "emojiGenericAnimations";
        }
        if (x7cVar instanceof a8c) {
            return "emojiChannelDefaultStatuses";
        }
        if (!(x7cVar instanceof z7c)) {
            return x7cVar instanceof g8c ? "premiumGifts" : x7cVar instanceof c8c ? "defaultTopicIcons" : x7cVar instanceof b8c ? "emojiDefaultStatuses" : x7cVar instanceof i8c ? "tonGifts" : "null";
        }
        return "dice" + ((z7c) x7cVar).emoticon;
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
    public final void A0(long j, int i, qv0 qv0Var) {
        Intent L;
        tub O0;
        qzc qzcVar;
        qzc b22;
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
                tg4.g(e, z2);
                return;
            }
        } else {
            try {
                L = K(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                tg4.g(e, z2);
                return;
            }
        }
        Intent intent = L;
        if (intent == null) {
            if (qv0Var != null) {
                qv0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (fj3.B(j)) {
            TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
            if (c1 == null) {
                if (qv0Var != null) {
                    qv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
        } else if (fj3.D(j)) {
            b22 = getMessagesController().b2(Long.valueOf(j));
        } else {
            if (!fj3.y(j)) {
                if (qv0Var != null) {
                    qv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            O0 = getMessagesController().O0(Long.valueOf(-j));
            qzcVar = null;
            if (qzcVar != null) {
                if (O0 == null) {
                    if (qv0Var != null) {
                        qv0Var.a(Boolean.FALSE);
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
                m = n6f.r(gj7.w1(this.currentAccount).b2(Long.valueOf(j)));
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                if (userProfilePhoto != null) {
                    fileLocation = userProfilePhoto.photo_small;
                    TLRPC.FileLocation fileLocation32 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation32;
                }
                str = m;
                fileLocation2 = null;
            } else {
                if (n6f.B(qzcVar)) {
                    M0 = ki6.M0(2131745828, null);
                } else if (n6f.D(qzcVar)) {
                    M0 = ki6.M0(2131745463, null);
                } else {
                    m = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto2 = qzcVar.photo;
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
                            } else if (qzcVar != null) {
                                if (qzcVar.bot) {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_bot));
                                } else {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_user));
                                }
                            } else if (!pe2.T(O0) || O0.megagroup) {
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
                        vra vraVar = new vra();
                        vraVar.a = context;
                        vraVar.b = str2 + j;
                        vraVar.e = str;
                        vraVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            vraVar.h = IconCompat.c(bitmap);
                        } else if (qzcVar != null) {
                            if (qzcVar.bot) {
                                vraVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                vraVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!pe2.T(O0) || O0.megagroup) {
                            vraVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            vraVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (qv0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, qv0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(vraVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = vraVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        asa.s(context2, vraVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(og4.M(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        tg4.g(th2, z2);
                        if (Build.VERSION.SDK_INT >= 26) {
                        }
                    }
                }
                if (!z || bitmap != null) {
                    int M = nm.M(58.0f);
                    Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    Canvas canvas = new Canvas(createBitmap);
                    if (z) {
                        sd0 sd0Var = new sd0(0, qzcVar);
                        if (n6f.B(qzcVar)) {
                            sd0Var.f(12);
                        } else {
                            sd0Var.f(1);
                        }
                        sd0Var.setBounds(0, 0, M, M);
                        sd0Var.draw(canvas);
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
                    int M2 = nm.M(15.0f);
                    int i4 = i3 - M2;
                    int M3 = i4 - nm.M(2.0f);
                    int M4 = i4 - nm.M(2.0f);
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
            int M5 = nm.M(58.0f);
            Bitmap createBitmap2 = Bitmap.createBitmap(M5, M5, Bitmap.Config.ARGB_8888);
            createBitmap2.eraseColor(0);
            Canvas canvas2 = new Canvas(createBitmap2);
            if (z) {
            }
            Drawable drawable2 = a.b.getResources().getDrawable(R.drawable.book_logo);
            int M22 = nm.M(15.0f);
            int i42 = i3 - M22;
            int M32 = i42 - nm.M(2.0f);
            int M42 = i42 - nm.M(2.0f);
            drawable2.setBounds(M32, M42, M32 + M22, M22 + M42);
            drawable2.draw(canvas2);
            canvas2.setBitmap(null);
            bitmap = createBitmap2;
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }
        qzcVar = b22;
        O0 = null;
        if (qzcVar != null) {
        }
        z = false;
        if (z) {
        }
        if (!z) {
        }
        int M52 = nm.M(58.0f);
        Bitmap createBitmap22 = Bitmap.createBitmap(M52, M52, Bitmap.Config.ARGB_8888);
        createBitmap22.eraseColor(0);
        Canvas canvas22 = new Canvas(createBitmap22);
        if (z) {
        }
        Drawable drawable22 = a.b.getResources().getDrawable(R.drawable.book_logo);
        int M222 = nm.M(15.0f);
        int i422 = i3 - M222;
        int M322 = i422 - nm.M(2.0f);
        int M422 = i422 - nm.M(2.0f);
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
                ((dqb) arrayList2.get(i4)).positionInList = i4;
                hashMap.put(((dqb) arrayList2.get(i4)).reaction, (dqb) arrayList2.get(i4));
                if (!((dqb) arrayList2.get(i4)).inactive) {
                    arrayList3.add((dqb) arrayList2.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            nm.h3(new fy6(this, (byte) 7));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new dw6(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            W0(false, Integer.valueOf(i));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final sy6 sy6Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            sy6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: hy6
                @Override // java.lang.Runnable
                public final void run() {
                    sy6 sy6Var2 = sy6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = sy6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? sy6Var2.getMessagesController().d3 : (b == 3 || b == 7) ? yv7.d3 : b == 2 ? sy6Var2.getMessagesController().c3 : sy6Var2.getMessagesController().b3;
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
                        tg4.g(e, true);
                    }
                }
            });
        } else {
            sy6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            nm.h3(new iy6(sy6Var, z3, i4, arrayList2));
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
        h0e h0eVar = new h0e();
        h0eVar.stickerset = new g8c();
        getConnectionsManager().sendRequest(h0eVar, new pv6(this, (byte) 5));
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        nm.h3(new k23((Object) this, i, (byte) 24));
        Utilities.d.b(new bw6(this, z, arrayList, i3, j, i, runnable));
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

    public final void D1(long j, long j3, myb mybVar) {
        q1c q1cVar;
        if (mybVar != null && (q1cVar = mybVar.ai_style) != null) {
            H1(j, q1cVar);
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

    public final void E1(e eVar, boolean z, int i, bed bedVar) {
        int size = bedVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(bedVar.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(yv7.a1, bedVar.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<rrc> arrayList = bedVar.sets;
        ucb ucbVar = new ucb(parentActivity);
        rrc rrcVar = arrayList.get(0);
        boolean z2 = rrcVar.set.masks;
        ze zeVar = ucbVar.a;
        if (z2) {
            ucbVar.d = true;
            zeVar.V = ki6.M0(2131754084, null);
        } else {
            ucbVar.d = false;
            zeVar.V = ki6.M0(2131754079, null);
        }
        ucbVar.c = new ArrayList(arrayList);
        ucbVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        ucbVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        cke.X(textView, aje.A6, null);
        textView.setGravity(nqh.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(nm.M(23.0f), nm.M(10.0f), nm.M(23.0f), 0);
        if (rrcVar.set.masks) {
            textView.setText(ki6.M0(2131754085, null));
        } else {
            textView.setText(ki6.M0(2131754080, null));
        }
        linearLayout.addView(textView, nqh.o(-2, -2));
        kf9 kf9Var = new kf9(parentActivity, null);
        zeVar.getContext();
        kf9Var.setLayoutManager(new tb6(1, false));
        kf9Var.setAdapter(new m82(ucbVar, parentActivity, (byte) 25));
        kf9Var.setVerticalScrollBarEnabled(false);
        kf9Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        kf9Var.setGlowColor(-657673);
        linearLayout.addView(kf9Var, nqh.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        ucbVar.g(ki6.M0(2131751964, null), new t6a((byte) 24));
        if (eVar2 != null) {
            ucbVar.j(ki6.M0(2131745051, null), new saa(ucbVar, (byte) 21));
        }
        eVar.showDialog(zeVar);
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
        h0e h0eVar = new h0e();
        h0eVar.stickerset = new i8c();
        getConnectionsManager().sendRequest(h0eVar, new pv6(this, (byte) 9));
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
        tub tubVar;
        qzc qzcVar;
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
            if (fna.o == null) {
                fna.o = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", fna.o).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            if (z) {
                asa.o(a.b);
            } else {
                List f = asa.f(a.b);
                if (f != null && !f.isEmpty()) {
                    arrayList4.add("compose");
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        arrayList4.add("did3_" + xa7.G1(((tsc) arrayList2.get(i5)).peer));
                    }
                    for (int i6 = 0; i6 < f.size(); i6++) {
                        String str3 = ((vra) f.get(i6)).b;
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
                    asa.p(a.b, arrayList5);
                }
            }
            Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            vra vraVar = new vra();
            vraVar.a = context;
            vraVar.b = "compose";
            String str4 = 0;
            vraVar.e = ki6.M0(2131747909, null);
            vraVar.f = ki6.M0(2131747909, null);
            vraVar.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            vraVar.m = 0;
            vraVar.c = new Intent[]{intent};
            if (TextUtils.isEmpty(vraVar.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = vraVar.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                asa.n(a.b, vraVar);
            } else {
                arrayList6.add(vraVar);
                if (arrayList3.contains("compose")) {
                    asa.A(a.b, arrayList6);
                } else {
                    asa.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet = new HashSet(1);
            hashSet.add(b2);
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                Intent intent2 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long G1 = xa7.G1(((tsc) arrayList2.get(i7)).peer);
                if (fj3.D(G1)) {
                    intent2.putExtra("userId", G1);
                    qzcVar = getMessagesController().b2(Long.valueOf(G1));
                    i = i7;
                    tubVar = str4;
                } else {
                    i = i7;
                    long j = -G1;
                    tub O0 = getMessagesController().O0(Long.valueOf(j));
                    intent2.putExtra("chatId", j);
                    tubVar = O0;
                    qzcVar = str4;
                }
                if ((qzcVar == null || n6f.z(qzcVar)) && tubVar == null) {
                    i3 = i4;
                    bitmap = str4;
                } else if (qzcVar != null) {
                    str = hx2.m(i4, qzcVar.first_name, qzcVar.last_name);
                    TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                    if (userProfilePhoto != null) {
                        fileLocation = userProfilePhoto.photo_small;
                        int i8 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", fna.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                getFileLoader().getClass();
                                bitmap2 = BitmapFactory.decodeFile(og4.M(fileLocation, str4, true, true).toString());
                                if (bitmap2 != null) {
                                    try {
                                        int M = nm.M(48.0f);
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
                                                    path.addCircle(M / 2, M / 2, (M / 2) - nm.M(2.0f), Path.Direction.CW);
                                                    h2.toggleInverseFillType();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = null;
                                                    tg4.g(th, true);
                                                    String str5 = "did3_" + G1;
                                                    if (TextUtils.isEmpty(str2)) {
                                                    }
                                                    Context context2 = a.b;
                                                    vra vraVar2 = new vra();
                                                    vraVar2.a = context2;
                                                    vraVar2.b = str5;
                                                    vraVar2.e = r1;
                                                    vraVar2.f = r1;
                                                    vraVar2.m = i + 1;
                                                    Intent[] intentArr2 = new Intent[1];
                                                    intentArr2[i8] = intent2;
                                                    vraVar2.c = intentArr2;
                                                    if (fna.s0) {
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
                                                tg4.g(th, true);
                                                String str52 = "did3_" + G1;
                                                if (TextUtils.isEmpty(str2)) {
                                                }
                                                Context context22 = a.b;
                                                vra vraVar22 = new vra();
                                                vraVar22.a = context22;
                                                vraVar22.b = str52;
                                                vraVar22.e = r1;
                                                vraVar22.f = r1;
                                                vraVar22.m = i + 1;
                                                Intent[] intentArr22 = new Intent[1];
                                                intentArr22[i8] = intent2;
                                                vraVar22.c = intentArr22;
                                                if (fna.s0) {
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
                                        g2.set(nm.M(2.0f), nm.M(2.0f), nm.M(46.0f), nm.M(46.0f));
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
                                        tg4.g(th, true);
                                        String str522 = "did3_" + G1;
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        Context context222 = a.b;
                                        vra vraVar222 = new vra();
                                        vraVar222.a = context222;
                                        vraVar222.b = str522;
                                        vraVar222.e = r1;
                                        vraVar222.f = r1;
                                        vraVar222.m = i + 1;
                                        Intent[] intentArr222 = new Intent[1];
                                        intentArr222[i8] = intent2;
                                        vraVar222.c = intentArr222;
                                        if (fna.s0) {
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
                        String str5222 = "did3_" + G1;
                        String str6 = TextUtils.isEmpty(str2) ? " " : str2;
                        Context context2222 = a.b;
                        vra vraVar2222 = new vra();
                        vraVar2222.a = context2222;
                        vraVar2222.b = str5222;
                        vraVar2222.e = str6;
                        vraVar2222.f = str6;
                        vraVar2222.m = i + 1;
                        Intent[] intentArr2222 = new Intent[1];
                        intentArr2222[i8] = intent2;
                        vraVar2222.c = intentArr2222;
                        if (fna.s0) {
                            i3 = i8;
                            du duVar = new du(i3);
                            duVar.addAll(hashSet);
                            vraVar2222.j = duVar;
                        } else {
                            i3 = i8;
                        }
                        if (bitmap2 != null) {
                            vraVar2222.h = IconCompat.c(bitmap2);
                        } else {
                            vraVar2222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(vraVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = vraVar2222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            asa.n(context3, vraVar2222);
                        } else {
                            if (TextUtils.isEmpty(vraVar2222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr4 = vraVar2222.c;
                            if (intentArr4 == null || intentArr4.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(vraVar2222);
                            if (arrayList3.contains(str5222)) {
                                asa.A(a.b, arrayList6);
                            } else {
                                asa.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = str4;
                    int i82 = i4;
                    intent2.putExtra("currentAccount", this.currentAccount);
                    intent2.setAction("com.tmessages.openchat" + G1);
                    intent2.putExtra("dialogId", G1);
                    intent2.putExtra("hash", fna.o);
                    intent2.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str52222 = "did3_" + G1;
                    if (TextUtils.isEmpty(str2)) {
                    }
                    Context context22222 = a.b;
                    vra vraVar22222 = new vra();
                    vraVar22222.a = context22222;
                    vraVar22222.b = str52222;
                    vraVar22222.e = str6;
                    vraVar22222.f = str6;
                    vraVar22222.m = i + 1;
                    Intent[] intentArr22222 = new Intent[1];
                    intentArr22222[i82] = intent2;
                    vraVar22222.c = intentArr22222;
                    if (fna.s0) {
                    }
                    if (bitmap2 != null) {
                    }
                    if (z) {
                    }
                } else {
                    String str7 = tubVar.title;
                    TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                    if (chatPhoto != null) {
                        TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                        str = str7;
                        fileLocation = fileLocation2;
                        int i822 = i4;
                        intent2.putExtra("currentAccount", this.currentAccount);
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", fna.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str522222 = "did3_" + G1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context222222 = a.b;
                        vra vraVar222222 = new vra();
                        vraVar222222.a = context222222;
                        vraVar222222.b = str522222;
                        vraVar222222.e = str6;
                        vraVar222222.f = str6;
                        vraVar222222.m = i + 1;
                        Intent[] intentArr222222 = new Intent[1];
                        intentArr222222[i822] = intent2;
                        vraVar222222.c = intentArr222222;
                        if (fna.s0) {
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
                        intent2.setAction("com.tmessages.openchat" + G1);
                        intent2.putExtra("dialogId", G1);
                        intent2.putExtra("hash", fna.o);
                        intent2.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str5222222 = "did3_" + G1;
                        if (TextUtils.isEmpty(str2)) {
                        }
                        Context context2222222 = a.b;
                        vra vraVar2222222 = new vra();
                        vraVar2222222.a = context2222222;
                        vraVar2222222.b = str5222222;
                        vraVar2222222.e = str6;
                        vraVar2222222.f = str6;
                        vraVar2222222.m = i + 1;
                        Intent[] intentArr2222222 = new Intent[1];
                        intentArr2222222[i8222] = intent2;
                        vraVar2222222.c = intentArr2222222;
                        if (fna.s0) {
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

    public final void F1(long j, long j3, ny6 ny6Var) {
        SharedPreferences l = mq1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (ny6Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, ny6Var.toString()).apply();
            this.U1.k(hash, ny6Var);
        }
    }

    public final void G(long j, long j3, boolean z) {
        xo6 xo6Var = this.x1;
        xo6 xo6Var2 = (xo6) xo6Var.f(j);
        myb mybVar = xo6Var2 != null ? (myb) xo6Var2.f(j3) : null;
        if (mybVar != null) {
            if (z) {
                t6c t6cVar = mybVar.reply_to;
                if (t6cVar != null) {
                    if (t6cVar.reply_to_msg_id == 0) {
                        return;
                    } else {
                        t6cVar.reply_to_msg_id = 0;
                    }
                }
                mybVar.flags &= -2;
                W1(j, j3, mybVar.message, mybVar.entities, null, null, null, 0L, mybVar.no_webpage, true, null);
                return;
            }
            xo6 xo6Var3 = (xo6) xo6Var.f(j);
            if (xo6Var3 != null) {
                xo6Var3.l(j3);
                if (xo6Var3.m() == 0) {
                    xo6Var.l(j);
                }
            }
            xo6 xo6Var4 = this.y1;
            xo6 xo6Var5 = (xo6) xo6Var4.f(j);
            if (xo6Var5 != null) {
                xo6Var5.l(j3);
                if (xo6Var5.m() == 0) {
                    xo6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().o5(null);
                getNotificationCenter().k(yv7.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = vs8.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = vs8.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void G0(int i, boolean z) {
        if (!z) {
            jxd jxdVar = new jxd();
            jxdVar.limit = 0;
            jxdVar.masks = i == 1;
            jxdVar.emojis = i == 5;
            getConnectionsManager().sendRequest(jxdVar, new i32(this, i, (byte) 2));
            return;
        }
        int i3 = gj7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            G0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(yv7.b1, Integer.valueOf(i));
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
                rh4.v(1, arrayListArr[0]);
            }
            k3d k3dVar = new k3d();
            k3dVar.hash = this.H0[0];
            k3dVar.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new kg4((Object) this, i, (Object) k3dVar, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().o5(null);
            getNotificationCenter().k(yv7.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, q1c q1cVar) {
        l();
        if (B0(q1cVar)) {
            q1cVar = null;
        }
        xo6 xo6Var = this.u1;
        if (k((q1c) xo6Var.f(j), q1cVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (q1cVar == null) {
            xo6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            xo6Var.k(j, q1cVar);
            try {
                SerializedData serializedData = new SerializedData(q1cVar.getObjectSize());
                q1cVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(yv7.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(yv7.U0, new Object[0]);
        getNotificationCenter().k(yv7.V0, new Object[0]);
        getNotificationCenter().k(yv7.W0, new Object[0]);
        getNotificationCenter().k(yv7.X0, new Object[0]);
        getMessagesStorage().a.b(new fy6(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, i35 i35Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new fy6(this, (byte) 16));
            return;
        }
        lxd lxdVar = new lxd();
        lxdVar.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(lxdVar, new i04(this, i35Var, (byte) 27));
    }

    public final void I1(long j, oqb oqbVar) {
        if (oqbVar == null) {
            return;
        }
        this.B1.put(oqbVar.user_id + "_" + j, oqbVar);
        getMessagesStorage().a.b(new ti6((Object) this, (Object) oqbVar, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (fj3.n(((tsc) this.m1.get(i)).peer) == j) {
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
        jzb jzbVar;
        Throwable th;
        SharedPreferences l = mq1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
        jzb jzbVar2 = null;
        if (z) {
            string = l.getString("profile", null);
            j = l.getLong("profile_last_check", 0L);
        } else {
            string = l.getString("group", null);
            j = l.getLong("group_last_check", 0L);
        }
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                jzbVar = (jzb) izb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    if (z) {
                        this.P1 = jzbVar;
                    } else {
                        this.Q1 = jzbVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    tg4.g(th, true);
                    jzbVar2 = jzbVar;
                    if (jzbVar2 == null) {
                    }
                    skd skdVar = new skd();
                    if (jzbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(skdVar, new lk1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                jzbVar = null;
                th = th3;
            }
            jzbVar2 = jzbVar;
        }
        if (jzbVar2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = y21.a;
            return;
        }
        skd skdVar2 = new skd();
        if (jzbVar2 != null) {
            skdVar2.hash = jzbVar2.hash;
        }
        getConnectionsManager().sendRequest(skdVar2, new lk1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void J1(wl7 wl7Var, TLRPC.Message message) {
        SQLiteCursor queryFinalized;
        if (wl7Var != null) {
            try {
                if (wl7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + wl7Var.a + " AND tid = " + wl7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + wl7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < message.id || xa7.s3(intValue) || xa7.s3(message.id)) {
                    SQLitePreparedStatement executeFast = wl7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    xa7.F5(message);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                    message.serializeToStream(nativeByteBuffer);
                    long j = wl7Var.b;
                    long j3 = wl7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, wl7Var.b);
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
                    nm.h3(new gw6(this, wl7Var, message));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!fj3.D(j)) {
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

    public final void K0(long j, long j3, boolean z, int i, we7 we7Var) {
        if (z) {
            oqb oqbVar = (oqb) this.B1.get(j + "_" + j3);
            if (oqbVar != null) {
                getNotificationCenter().k(yv7.F0, oqbVar, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new ce2(this, j, j3, we7Var, i, (byte) 1));
    }

    public final void K1(String str, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new ua6((Object) this, (Object) tL_messages_stickerSet, (Object) str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (fj3.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (fj3.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!fj3.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final oqb L0(long j, long j3) {
        oqb oqbVar;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = vs8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
            oqbVar = null;
        } else {
            oqbVar = oqb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        }
        queryFinalized.dispose();
        return oqbVar;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: vw6
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                sy6 sy6Var = sy6.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    int i4 = 4;
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        i4 += ((rrc) arrayList5.get(i5)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i4);
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList4.size() << 3) + 4);
                    nativeByteBuffer.writeInt32(arrayList5.size());
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((rrc) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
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
                    tg4.g(e, true);
                }
            }
        });
    }

    public final void M0(wl7 wl7Var, boolean z) {
        TLRPC.Message message = (TLRPC.Message) this.D1.get(wl7Var);
        byte b = 0;
        if (message != null) {
            getNotificationCenter().k(yv7.I0, message, wl7Var);
        } else {
            getMessagesStorage().a.b(new dy6(this, wl7Var, z, b));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new te7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new hkd((byte) 29), new pv6(this, (byte) 1));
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
        xo6 xo6Var = this.Q;
        if (xo6Var.d(j)) {
            xo6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
        }
        Z1(tL_messages_stickerSet);
        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet.set;
        int i4 = stickerSet3.masks ? 1 : stickerSet3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(yv7.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i, boolean z) {
        mkd mkdVar;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new jx1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            zkd zkdVar = new zkd();
            zkdVar.hash = jArr[i];
            mkdVar = zkdVar;
        } else if (i == 1) {
            rkd rkdVar = new rkd();
            rkdVar.hash = jArr[i];
            mkdVar = rkdVar;
        } else {
            mkd mkdVar2 = new mkd();
            mkdVar2.hash = jArr[i];
            mkdVar = mkdVar2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mkdVar, new qx6(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(boolean z, boolean z2) {
        qyd qydVar;
        long j;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        byte b = 0;
        if (z2) {
            getMessagesStorage().a.b(new tv6(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            pyd pydVar = new pyd();
            long j3 = jArr[1];
            pydVar.hash = j3;
            j = j3;
            qydVar = pydVar;
        } else {
            qyd qydVar2 = new qyd();
            long j4 = jArr[0];
            qydVar2.hash = j4;
            qydVar = qydVar2;
            j = j4;
        }
        getConnectionsManager().sendRequest(qydVar, new wv6(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new e90(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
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
                getMessagesStorage().a.b(new jw6(this, str, b));
            }
        }
    }

    public final void P0(TLRPC.StickerSet stickerSet, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new vm6((Object) this, (Object) stickerSet, (byte) 22));
            return;
        }
        h0e h0eVar = new h0e();
        f8c f8cVar = new f8c();
        h0eVar.stickerset = f8cVar;
        f8cVar.id = stickerSet.id;
        f8cVar.access_hash = stickerSet.access_hash;
        getConnectionsManager().sendRequest(h0eVar, new pv6(this, (byte) 7));
    }

    public final void Q(x7c x7cVar, w7f w7fVar) {
        String z0 = z0(x7cVar);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(w7fVar);
            return;
        }
        arrayList.add(w7fVar);
        h0e h0eVar = new h0e();
        h0eVar.stickerset = x7cVar;
        getConnectionsManager().sendRequest(h0eVar, new kw6(this, z0, (byte) 1));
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
            getMessagesStorage().a.b(new fy6(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        jtd jtdVar = new jtd();
        jtdVar.hash = 0L;
        jtdVar.bots_pm = false;
        jtdVar.correspondents = true;
        jtdVar.groups = false;
        jtdVar.channels = false;
        jtdVar.bots_inline = true;
        jtdVar.bots_guestchat = true;
        jtdVar.bots_app = true;
        jtdVar.offset = 0;
        jtdVar.limit = 20;
        getConnectionsManager().sendRequestTyped(jtdVar, new lc((byte) 0), new iz4((Object) this, (byte) 17));
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((tsc) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                otd otdVar = new otd();
                otdVar.category = usc.c;
                otdVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(otdVar, new ag1((byte) 2));
                getMessagesStorage().a.b(new nx6(this, j, 1));
                getNotificationCenter().k(yv7.V0, new Object[0]);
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
        lx6 lx6Var = new lx6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            lx6Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        nm.h3(new ke5((Object) this, (Object) zArr, (Object) arrayListArr, (Object) lx6Var, (byte) 26));
        nm.i3(new vm6((Object) zArr, (Object) lx6Var, (byte) 21), 900L);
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
    public final void R0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, id9 id9Var, String str) {
        final boolean z;
        n2e n2eVar;
        if (fj3.y(j)) {
            if (pe2.S(this.currentAccount, -j)) {
                z = true;
                if (y21.a) {
                    tg4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || fj3.B(j)) {
                    my6 my6Var = new my6(this, i, j, i4, j3, i5, id9Var, i3, i7, i6, z, i8);
                    xl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(my6Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(my6Var);
                    return;
                }
                n2eVar = new n2e();
                n2eVar.limit = i;
                if (i4 == 0) {
                    n2eVar.offset_id = i4;
                    n2eVar.add_offset = -i;
                } else {
                    n2eVar.offset_id = i3;
                }
                if (id9Var != null) {
                    n2eVar.flags |= 8;
                    n2eVar.saved_reaction.add(id9Var.g());
                }
                if (i5 != 0) {
                    n2eVar.filter = new ggc();
                } else if (i5 == 6) {
                    n2eVar.filter = new hgc();
                } else if (i5 == 7) {
                    n2eVar.filter = new lgc();
                } else if (i5 == 1) {
                    n2eVar.filter = new cgc();
                } else if (i5 == 2) {
                    n2eVar.filter = new jgc();
                } else if (i5 == 3) {
                    n2eVar.filter = new kgc();
                } else if (i5 == 4) {
                    n2eVar.filter = new egc();
                } else if (i5 == 5) {
                    n2eVar.filter = new dgc();
                } else if (i5 == 8) {
                    n2eVar.filter = new igc();
                }
                if (TextUtils.isEmpty(str)) {
                    n2eVar.q = str;
                } else {
                    n2eVar.q = "";
                }
                n2eVar.peer = getMessagesController().n1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        n2eVar.saved_peer_id = getMessagesController().n1(j3);
                        n2eVar.flags |= 4;
                    } else {
                        n2eVar.top_msg_id = (int) j3;
                        n2eVar.flags |= 2;
                    }
                }
                if (n2eVar.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(n2eVar, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: cy6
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
                            pcd pcdVar = (pcd) tLObject;
                            sy6 sy6Var = sy6.this;
                            gj7 messagesController = sy6Var.getMessagesController();
                            ArrayList<TLRPC.Message> arrayList2 = pcdVar.messages;
                            long j4 = this.b;
                            messagesController.w4(arrayList2, j4);
                            ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            sy6Var.x1(pcdVar, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (y21.a) {
        }
        if (i6 == 0) {
        }
        n2eVar = new n2e();
        n2eVar.limit = i;
        if (i4 == 0) {
        }
        if (id9Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        n2eVar.peer = getMessagesController().n1(j);
        if (j3 != 0) {
        }
        if (n2eVar.peer != null) {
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
            if (i == ((xa7) arrayList.get(i4)).j1()) {
                this.g1.add((xa7) arrayList.remove(i4));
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
            if (i == ((xa7) arrayList2.get(i5)).j1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((xa7) this.e1.get(i3)).j1()) {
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
        int i = 0;
        for (int i3 = 0; i3 < this.m1.size(); i3++) {
            if (((tsc) this.m1.get(i3)).peer.user_id == j) {
                this.m1.remove(i3);
                getNotificationCenter().k(yv7.U0, new Object[0]);
                otd otdVar = new otd();
                otdVar.category = usc.f;
                otdVar.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new nx6(this, j, i));
                getConnectionsManager().sendRequest(otdVar, new ag1((byte) 2));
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
        String string = gj7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((dqb) arrayList.get(0)).reaction;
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
                    if (!(TLdeserialize.action instanceof ycc)) {
                        TLdeserialize.readAttachPath(byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        xl7.d(TLdeserialize, arrayList8, arrayList9, null);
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
                        if (!(TLdeserialize2.action instanceof ycc)) {
                            TLdeserialize2.readAttachPath(byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            xl7.d(TLdeserialize2, arrayList8, arrayList9, null);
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
                xqd xqdVar = new xqd();
                xqdVar.channel = getMessagesController().j1(j3);
                xqdVar.id = gj7.m1(arrayList4);
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(xqdVar, new yv6(this, j3, j, arrayList4));
            } else {
                arrayList2 = arrayList9;
                bzd bzdVar = new bzd();
                bzdVar.id = gj7.m1(arrayList4);
                getConnectionsManager().sendRequest(bzdVar, new xe7((Object) this, j, (Object) arrayList4, (byte) 4));
            }
            if (arrayList5.isEmpty()) {
                return null;
            }
            if (!arrayList8.isEmpty()) {
                getMessagesStorage().n0(arrayList8, arrayList6, false);
            }
            if (arrayList2.isEmpty()) {
                arrayList3 = arrayList7;
            } else {
                arrayList3 = arrayList7;
                getMessagesStorage().S(TextUtils.join(charSequence, arrayList2), arrayList3);
            }
            if (z) {
                return n(arrayList5, arrayList6, arrayList3, true, true);
            }
            n(arrayList5, arrayList6, arrayList3, true, false);
            return null;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new qy4(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(yv7.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final myb U(long j, long j3) {
        xo6 xo6Var = (xo6) this.x1.f(j);
        if (xo6Var == null) {
            return null;
        }
        return (myb) xo6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        xo6 xo6Var = this.t1;
        if (xo6Var.h(j) >= 0) {
            return;
        }
        xo6Var.k(j, Boolean.TRUE);
        final n2e n2eVar = new n2e();
        n2eVar.peer = getMessagesController().n1(j);
        n2eVar.limit = 40;
        n2eVar.offset_id = i;
        n2eVar.q = "";
        n2eVar.filter = new bgc((byte) 5);
        getConnectionsManager().sendRequest(n2eVar, new RequestDelegate() { // from class: tx6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i4;
                boolean z;
                xo6 xo6Var2;
                sy6 sy6Var = sy6.this;
                sy6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z2 = tLObject instanceof pcd;
                int i5 = i3;
                if (z2) {
                    pcd pcdVar = (pcd) tLObject;
                    xo6 xo6Var3 = new xo6();
                    for (int i6 = 0; i6 < pcdVar.users.size(); i6++) {
                        qzc qzcVar = pcdVar.users.get(i6);
                        xo6Var3.k(qzcVar.id, qzcVar);
                    }
                    xo6 xo6Var4 = new xo6();
                    for (int i7 = 0; i7 < pcdVar.chats.size(); i7++) {
                        tub tubVar = pcdVar.chats.get(i7);
                        xo6Var4.k(tubVar.id, tubVar);
                    }
                    sy6Var.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                    sy6Var.getMessagesController().q4(pcdVar.users, false);
                    sy6Var.getMessagesController().j4(pcdVar.chats, false);
                    int size = pcdVar.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TLRPC.Message message = pcdVar.messages.get(i8);
                        if ((message instanceof TLRPC.TL_messageService) || (message instanceof TLRPC.TL_messageEmpty)) {
                            xo6Var2 = xo6Var4;
                        } else {
                            arrayList.add(Integer.valueOf(message.id));
                            xo6Var2 = xo6Var4;
                            hashMap.put(Integer.valueOf(message.id), new xa7(sy6Var.currentAccount, message, xo6Var3, xo6Var2, false, false));
                        }
                        i8++;
                        xo6Var4 = xo6Var2;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = pcdVar.messages.size() >= n2eVar.limit ? 0 : 1;
                    i4 = Math.max(pcdVar.count, pcdVar.messages.size());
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
                xl7 messagesStorage = sy6Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.j2(j3, arrayList, true, i4, i, z, hashMap);
                nm.h3(new rw6(sy6Var, j3, (byte) 3));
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
                        nm.h3(new ov6(this, tL_messages_stickerSet, (byte) 2));
                        z2 = true;
                    } else {
                        xo6 xo6Var = new xo6();
                        int size = tL_messages_stickerSet.documents.size();
                        for (int i = 0; i < size; i++) {
                            TLRPC.Document document = tL_messages_stickerSet.documents.get(i);
                            xo6Var.k(document.id, document);
                        }
                        int size2 = tL_messages_stickerSet2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            TLRPC.Document document2 = (TLRPC.Document) xo6Var.f(tL_messages_stickerSet2.documents.get(i3).id);
                            if (document2 != null) {
                                tL_messages_stickerSet2.documents.set(i3, document2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new ov6(this, tL_messages_stickerSet2, (byte) 3));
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

    public final ny6 V(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                ny6 ny6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                ny6 ny6Var2 = new ny6();
                                ny6Var2.a = split[0];
                                ny6Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    ny6Var2.c = Integer.parseInt(split2[0]) != 0;
                                    ny6Var2.d = Float.parseFloat(split2[1]);
                                    ny6Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    ny6Var2.c = Integer.parseInt(split[4]) != 0;
                                    ny6Var2.d = 0.0f;
                                    ny6Var2.e = 1.0f;
                                }
                                ny6Var = ny6Var2;
                            }
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                if (ny6Var != null) {
                    this.U1.k(Long.parseLong(key), ny6Var);
                }
            }
            this.T1 = true;
        }
        return (ny6) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new fy6(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new bvd(), new pv6(this, (byte) 8));
        }
    }

    public final void V1(final long j, final long j3, myb mybVar, TLRPC.Message message, boolean z) {
        TLRPC.Message message2;
        String str;
        t6c t6cVar;
        tub O0;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(mybVar.message)) {
            t6c t6cVar2 = mybVar.reply_to;
            if (t6cVar2 instanceof v6c) {
                ((v6c) t6cVar2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        gj7 messagesController = getMessagesController();
        xo6 xo6Var = this.x1;
        xo6 xo6Var2 = this.y1;
        if (mybVar == null || (mybVar instanceof oyb)) {
            xo6 xo6Var3 = (xo6) xo6Var.f(j);
            if (xo6Var3 != null) {
                xo6Var3.l(j3);
                if (xo6Var3.m() == 0) {
                    xo6Var.l(j);
                }
            }
            xo6 xo6Var4 = (xo6) xo6Var2.f(j);
            if (xo6Var4 != null) {
                xo6Var4.l(j3);
                if (xo6Var4.m() == 0) {
                    xo6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = vs8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = vs8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            xo6 xo6Var5 = messagesController.W;
            yxb yxbVar = (yxb) xo6Var5.f(j);
            if (yxbVar != null && yxbVar.top_message == 0) {
                xo6Var5.l(yxbVar.id);
                messagesController.y.remove(yxbVar);
            }
        } else {
            xo6 xo6Var6 = (xo6) xo6Var.f(j);
            if (xo6Var6 == null) {
                xo6Var6 = new xo6();
                xo6Var.k(j, xo6Var6);
            }
            xo6Var6.k(j3, mybVar);
            if (j3 == 0) {
                messagesController.l4(j, mybVar);
            }
            try {
                SerializedData serializedData = new SerializedData(mybVar.getObjectSize());
                mybVar.serializeToStream(serializedData);
                if (j3 == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        xo6 xo6Var7 = (xo6) xo6Var2.f(j);
        qzc qzcVar = null;
        if (message != null || mybVar == null || mybVar.reply_to == null) {
            if (mybVar != null && mybVar.reply_to == null) {
                message2 = null;
            }
            message2 = message;
        } else {
            if (xo6Var7 != null) {
                message2 = (TLRPC.Message) xo6Var7.f(j3);
            }
            message2 = message;
        }
        if (message2 == null) {
            if (xo6Var7 != null) {
                xo6Var7.l(j3);
                if (xo6Var7.m() == 0) {
                    xo6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = vs8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (xo6Var7 == null) {
                xo6Var7 = new xo6();
                xo6Var2.k(j, xo6Var7);
            }
            xo6Var7.k(j3, message2);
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
                tg4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (mybVar != null && (t6cVar = mybVar.reply_to) != null && t6cVar.reply_to_msg_id != 0 && (message2 == null || ((message2.reply_to instanceof TLRPC.TL_messageReplyHeader) && message2.replyMessage == null))) {
                    final long m = (t6cVar.flags & 2) != 0 ? fj3.m(t6cVar.reply_to_peer_id) : j;
                    if (fj3.D(m)) {
                        qzcVar = getMessagesController().b2(Long.valueOf(m));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-m));
                    }
                    if (qzcVar != null || O0 != null) {
                        final long j4 = pe2.T(O0) ? O0.id : 0L;
                        final int i = mybVar.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: ly6
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLRPC.Message message3;
                                NativeByteBuffer byteBufferValue;
                                final sy6 sy6Var = sy6.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = sy6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    TLRPC.Message message4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            message3 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            message3.readAttachPath(byteBufferValue2, sy6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            message3 = null;
                                        }
                                        if (message3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            xo6 xo6Var8 = new xo6();
                                            xo6 xo6Var9 = new xo6();
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = message3.reply_to;
                                                if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        message3.replyMessage = TLdeserialize;
                                                        TLdeserialize.readAttachPath(byteBufferValue, sy6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLRPC.Message message5 = message3.replyMessage;
                                                        if (message5 != null) {
                                                            xl7.d(message5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (message3.replyMessage == null) {
                                                        xl7.c(message3, xo6Var8, xo6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                sy6Var.getMessagesStorage().p(e4, true);
                                            }
                                            sy6Var.getMessagesStorage().O0(xo6Var8, xo6Var9, arrayList, arrayList2, 0);
                                        }
                                        message4 = message3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (message4 != null) {
                                        nm.h3(new p50((Object) sy6Var, j6, j7, (Object) message4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        bzd bzdVar = new bzd();
                                        bzdVar.id.add(gj7.l1(i3));
                                        final byte b = 1;
                                        sy6Var.getConnectionsManager().sendRequest(bzdVar, new RequestDelegate() { // from class: tw6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                TLRPC.Message message6;
                                                TLRPC.Message message7;
                                                switch (b) {
                                                    case 0:
                                                        if (tL_error == null) {
                                                            pcd pcdVar = (pcd) tLObject;
                                                            if (!pcdVar.messages.isEmpty() && (message6 = pcdVar.messages.get(0)) != null) {
                                                                nm.h3(new p50((Object) sy6Var, j6, j7, (Object) message6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (tL_error == null) {
                                                            pcd pcdVar2 = (pcd) tLObject;
                                                            if (!pcdVar2.messages.isEmpty() && (message7 = pcdVar2.messages.get(0)) != null) {
                                                                nm.h3(new p50((Object) sy6Var, j6, j7, (Object) message7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    xqd xqdVar = new xqd();
                                    xqdVar.channel = sy6Var.getMessagesController().j1(j8);
                                    xqdVar.id.add(gj7.l1(i3));
                                    final byte b3 = 0;
                                    sy6Var.getConnectionsManager().sendRequest(xqdVar, new RequestDelegate() { // from class: tw6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            TLRPC.Message message6;
                                            TLRPC.Message message7;
                                            switch (b3) {
                                                case 0:
                                                    if (tL_error == null) {
                                                        pcd pcdVar = (pcd) tLObject;
                                                        if (!pcdVar.messages.isEmpty() && (message6 = pcdVar.messages.get(0)) != null) {
                                                            nm.h3(new p50((Object) sy6Var, j6, j7, (Object) message6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (tL_error == null) {
                                                        pcd pcdVar2 = (pcd) tLObject;
                                                        if (!pcdVar2.messages.isEmpty() && (message7 = pcdVar2.messages.get(0)) != null) {
                                                            nm.h3(new p50((Object) sy6Var, j6, j7, (Object) message7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    tg4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(yv7.Y0, Long.valueOf(j));
            }
        }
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
                qrc qrcVar = tL_messages_stickerSet.packs.get(i3);
                if (!qrcVar.documents.isEmpty() && TextUtils.equals(qrcVar.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(qrcVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new fy6(this, (byte) 15));
            return;
        }
        oxd oxdVar = new oxd();
        oxdVar.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(oxdVar, new pv6(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x023a, code lost:
    
        if (r10.b != r14.b) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024c, code lost:
    
        if (r0.rejected == r8.rejected) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f3, code lost:
    
        if (r0.reply_to_msg_id == r10.reply_to_msg_id) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ed, code lost:
    
        if ((r8 == r14 ? true : (r8 == null || r14 == null) ? false : android.text.TextUtils.equals(jt9.h(r8, null), jt9.h(r14, null))) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0208, code lost:
    
        if (r0.story_id != r10.story_id) goto L162;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(long j, long j3, CharSequence charSequence, ArrayList arrayList, TLRPC.Message message, pv1 pv1Var, gsc gscVar, long j4, boolean z, boolean z2, ylc ylcVar) {
        t6c t6cVar;
        boolean equals;
        TLRPC.Message message2 = (getMessagesController().z2(j) && j3 == 0) ? null : message;
        myb oybVar = (TextUtils.isEmpty(charSequence) && message2 == null && ylcVar == null) ? new oyb() : new nyb();
        oybVar.rich_message = ylcVar;
        oybVar.date = (int) (System.currentTimeMillis() / 1000);
        oybVar.message = charSequence == null ? "" : charSequence.toString();
        oybVar.no_webpage = z;
        if (j4 != 0) {
            oybVar.flags |= 128;
            oybVar.effect = j4;
        }
        if (message2 != null) {
            v6c v6cVar = new v6c();
            oybVar.reply_to = v6cVar;
            oybVar.flags |= 16;
            v6cVar.reply_to_msg_id = message2.id;
            if (pv1Var != null) {
                boolean z3 = pv1Var.m;
                if (z3) {
                    ArrayList arrayList2 = pv1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        oybVar.reply_to.quote_rich = new ArrayList<>(pv1Var.n);
                        t6c t6cVar2 = oybVar.reply_to;
                        t6cVar2.flags |= 16;
                        t6cVar2.quote_offset = z3 ? pv1Var.o : pv1Var.b;
                    }
                } else {
                    String str = pv1Var.i;
                    v6cVar.quote_text = str;
                    if (str != null) {
                        v6cVar.flags |= 20;
                        v6cVar.quote_offset = pv1Var.b;
                    }
                    ArrayList<TLRPC.MessageEntity> arrayList3 = pv1Var.j;
                    v6cVar.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        oybVar.reply_to.quote_entities = new ArrayList<>(oybVar.reply_to.quote_entities);
                        oybVar.reply_to.flags |= 8;
                    }
                }
                xa7 xa7Var = pv1Var.a;
                if (xa7Var != null && xa7Var.k != null) {
                    cic C1 = getMessagesController().C1(j);
                    cic cicVar = pv1Var.a.k.peer_id;
                    if (!xa7.K5(C1, cicVar)) {
                        t6c t6cVar3 = oybVar.reply_to;
                        t6cVar3.flags |= 2;
                        t6cVar3.reply_to_peer_id = getMessagesController().p1(cicVar);
                    }
                }
            } else if (j != xa7.E0(message2)) {
                t6c t6cVar4 = oybVar.reply_to;
                t6cVar4.flags |= 2;
                t6cVar4.reply_to_peer_id = getMessagesController().p1(getMessagesController().C1(xa7.E0(message2)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            oybVar.entities = arrayList;
            oybVar.flags |= 8;
        }
        tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(-j));
        if (pe2.p0(O0) && pe2.A(this.currentAccount, O0, 24)) {
            oybVar.flags |= 16;
            t6c t6cVar5 = oybVar.reply_to;
            if (t6cVar5 == null) {
                b7c b7cVar = new b7c();
                oybVar.reply_to = b7cVar;
                b7cVar.monoforum_peer_id = getMessagesController().n1(j3);
            } else {
                t6cVar5.monoforum_peer_id = getMessagesController().n1(j3);
                oybVar.reply_to.flags |= 32;
            }
        }
        if (gscVar != null) {
            oybVar.suggested_post = gscVar;
        }
        xo6 xo6Var = (xo6) this.x1.f(j);
        myb mybVar = xo6Var == null ? null : (myb) xo6Var.f(j3);
        if (!z2) {
            if (mybVar != null) {
                if (mybVar.message.equals(oybVar.message)) {
                    t6c t6cVar6 = mybVar.reply_to;
                    t6c t6cVar7 = oybVar.reply_to;
                    if (t6cVar6 != t6cVar7) {
                        boolean z4 = t6cVar6 instanceof v6c;
                        if (z4 == (t6cVar7 instanceof v6c)) {
                            if (z4) {
                                if (xa7.J5(t6cVar6.reply_to_peer_id, t6cVar7.reply_to_peer_id) && TextUtils.equals(t6cVar6.quote_text, t6cVar7.quote_text)) {
                                    ArrayList<TL_iv.RichText> arrayList4 = t6cVar6.quote_rich;
                                    if (arrayList4 != null || t6cVar7.quote_rich != null) {
                                        ArrayList<TL_iv.RichText> arrayList5 = t6cVar7.quote_rich;
                                    }
                                }
                            } else if (t6cVar6 instanceof c7c) {
                                if (xa7.J5(t6cVar6.peer, t6cVar7.peer)) {
                                }
                            }
                        }
                    }
                    gsc gscVar2 = mybVar.suggested_post;
                    gsc gscVar3 = oybVar.suggested_post;
                    if (gscVar2 != gscVar3) {
                        if ((gscVar2 == null) == (gscVar3 == null)) {
                            TL_stars.StarsAmount starsAmount = gscVar2.price;
                            TL_stars.StarsAmount starsAmount2 = gscVar3.price;
                            uk m = uk.m(starsAmount);
                            uk m2 = uk.m(starsAmount2);
                            if (m != m2) {
                                if (m != null) {
                                    if (m2 != null) {
                                        if (m.a == m2.a) {
                                        }
                                    }
                                }
                                if (gscVar2.schedule_date == gscVar3.schedule_date) {
                                    if (gscVar2.accepted == gscVar3.accepted) {
                                    }
                                }
                            }
                        }
                    }
                    ylc ylcVar2 = mybVar.rich_message;
                    ylc ylcVar3 = oybVar.rich_message;
                    if (ylcVar2 == ylcVar3) {
                        equals = true;
                    } else {
                        if ((ylcVar2 == null) == (ylcVar3 == null)) {
                            try {
                                SerializedData serializedData = new SerializedData(ylcVar2.getObjectSize());
                                SerializedData serializedData2 = new SerializedData(ylcVar3.getObjectSize());
                                ylcVar2.serializeToStream(serializedData);
                                ylcVar3.serializeToStream(serializedData2);
                                equals = Arrays.equals(serializedData.toByteArray(), serializedData2.toByteArray());
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                        equals = false;
                    }
                    if (equals && mybVar.no_webpage == oybVar.no_webpage && mybVar.effect == oybVar.effect) {
                        return;
                    }
                }
            } else if (TextUtils.isEmpty(oybVar.message) && (((t6cVar = oybVar.reply_to) == null || t6cVar.reply_to_msg_id == 0) && oybVar.effect == 0 && oybVar.rich_message == null && oybVar.suggested_post == null)) {
                return;
            }
        }
        V1(j, j3, oybVar, message2, false);
        if (j3 == 0 || pe2.c0(O0) || pe2.p0(O0)) {
            if (!fj3.B(j)) {
                k2e k2eVar = new k2e();
                k2eVar.entities = new ArrayList<>();
                k2eVar.peer = getMessagesController().n1(j);
                k2eVar.message = oybVar.message;
                k2eVar.no_webpage = oybVar.no_webpage;
                k2eVar.reply_to = oybVar.reply_to;
                k2eVar.suggested_post = oybVar.suggested_post;
                k2eVar.entities = oybVar.entities;
                ylc ylcVar4 = oybVar.rich_message;
                if (ylcVar4 != null) {
                    e7c e7cVar = new e7c();
                    e7cVar.rtl = ylcVar4.rtl;
                    e7cVar.blocks = new ArrayList<>(ylcVar4.blocks.size());
                    for (int i = 0; i < ylcVar4.blocks.size(); i++) {
                        e7cVar.blocks.add(vfa.x0(ylcVar4.blocks.get(i)));
                    }
                    ArrayList<TLRPC.Photo> arrayList6 = ylcVar4.photos;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        for (int i3 = 0; i3 < ylcVar4.photos.size(); i3++) {
                            TLRPC.Photo photo = ylcVar4.photos.get(i3);
                            f6c f6cVar = new f6c((byte) 0);
                            f6cVar.id = photo.id;
                            f6cVar.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            f6cVar.file_reference = bArr;
                            e7cVar.photos.add(f6cVar);
                        }
                        e7cVar.flags |= 4;
                    }
                    ArrayList<TLRPC.Document> arrayList7 = ylcVar4.documents;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        for (int i4 = 0; i4 < ylcVar4.documents.size(); i4++) {
                            TLRPC.Document document = ylcVar4.documents.get(i4);
                            i3c i3cVar = new i3c((byte) 0);
                            i3cVar.id = document.id;
                            i3cVar.access_hash = document.access_hash;
                            byte[] bArr2 = document.file_reference;
                            if (bArr2 == null) {
                                bArr2 = new byte[0];
                            }
                            i3cVar.file_reference = bArr2;
                            e7cVar.documents.add(i3cVar);
                        }
                        e7cVar.flags |= 8;
                    }
                    k2eVar.rich_message = e7cVar;
                }
                if ((oybVar.flags & 128) != 0) {
                    k2eVar.effect = oybVar.effect;
                    k2eVar.flags |= 128;
                }
                getConnectionsManager().sendRequest(k2eVar, new ag1((byte) 2));
            }
            getMessagesController().o5(null);
            getNotificationCenter().k(yv7.r, new Object[0]);
        }
    }

    public final void X(String[] strArr, String str, boolean z, py6 py6Var, boolean z2) {
        Y(strArr, str, z, py6Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final py6 py6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            py6Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(nz3.i);
            getMessagesStorage().a.b(new Runnable() { // from class: dx6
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
                    sy6 sy6Var = sy6.this;
                    String[] strArr2 = strArr;
                    py6 py6Var2 = py6Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = sy6Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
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
                        tg4.g(e, true);
                        Collections.sort(arrayList2, new qy4(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        nm.h3(new ke5((Object) sy6Var, (Object) strArr2, (Object) py6Var2, (Object) arrayList3, (byte) 27));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = nz3.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((lz3) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        oy6 oy6Var = new oy6();
                                        oy6Var.a = charSequence;
                                        oy6Var.b = "";
                                        arrayList2.add(oy6Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((oy6) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = ki6.D0().S0(lowerCase, false, false);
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
                            queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                oy6 oy6Var2 = new oy6();
                                oy6Var2.a = replace;
                                oy6Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(oy6Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new qy4(arrayList, (byte) 2));
                    if (z2) {
                        nm.h3(new ox6(py6Var2, arrayList2, str3, (byte) 1));
                    } else {
                        sy6Var.R(arrayList2, num, z3, z5, new ox6(py6Var2, arrayList2, str3, (byte) 0));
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
            final SharedPreferences l = mq1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = mq1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(X0(l));
            this.J1.addAll(X0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            rzd rzdVar = new rzd();
            rzdVar.hash = l.getLong("hash", 0L);
            rzdVar.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(rzdVar, new RequestDelegate(this) { // from class: ix6
                public final /* synthetic */ sy6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b4 = 0;
                            final sy6 sy6Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            nm.h3(new Runnable() { // from class: zx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    sy6 sy6Var2 = sy6Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = sy6Var2.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar = (cdd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(cddVar.reactions);
                                                sy6.X1(sharedPreferences2, cddVar.hash, cddVar.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                sy6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = sy6Var2.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar2 = (cdd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(cddVar2.reactions);
                                                sy6.X1(sharedPreferences2, cddVar2.hash, cddVar2.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                sy6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final sy6 sy6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            nm.h3(new Runnable() { // from class: zx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    sy6 sy6Var22 = sy6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = sy6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar = (cdd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(cddVar.reactions);
                                                sy6.X1(sharedPreferences22, cddVar.hash, cddVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                sy6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = sy6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar2 = (cdd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(cddVar2.reactions);
                                                sy6.X1(sharedPreferences22, cddVar2.hash, cddVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                sy6Var22.L1 = false;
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
            k0e k0eVar = new k0e();
            k0eVar.hash = l2.getLong("hash", 0L);
            k0eVar.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(k0eVar, new RequestDelegate(this) { // from class: ix6
                public final /* synthetic */ sy6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 0;
                            final sy6 sy6Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            nm.h3(new Runnable() { // from class: zx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    sy6 sy6Var22 = sy6Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = sy6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar = (cdd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(cddVar.reactions);
                                                sy6.X1(sharedPreferences22, cddVar.hash, cddVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                sy6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = sy6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar2 = (cdd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(cddVar2.reactions);
                                                sy6.X1(sharedPreferences22, cddVar2.hash, cddVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                sy6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 1;
                            final sy6 sy6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            nm.h3(new Runnable() { // from class: zx6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    sy6 sy6Var22 = sy6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = sy6Var22.I1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar = (cdd) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(cddVar.reactions);
                                                sy6.X1(sharedPreferences22, cddVar.hash, cddVar.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                sy6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = sy6Var22.J1;
                                            if (tL_error2 == null && (tLObject2 instanceof cdd)) {
                                                cdd cddVar2 = (cdd) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(cddVar2.reactions);
                                                sy6.X1(sharedPreferences22, cddVar2.hash, cddVar2.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                sy6Var22.L1 = false;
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

    public final void Y1(xo6 xo6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new di((Object) this, z, (Object) arrayList, (Object) xo6Var, (byte) 25));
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
                            h22 = nm.C(h22, "\n");
                        } else {
                            i10 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = nm.C("\n", h24);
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
                            charSequenceArr[0] = nm.C(h22, h23, h24);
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
                        if (!(charSequence2 instanceof Spanned) || ((cm2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), cm2.class)).length <= 0) {
                            CharSequence h25 = h2(0, i6, charSequenceArr[0]);
                            CharSequence h26 = h2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = nm.C(h25, h26, h2(indexOf + 1, charSequence3.length(), charSequence3));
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
            charSequenceArr[0] = nm.C(h27, h2(i6 + 2, charSequence4.length(), charSequence4));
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
            the[] theVarArr = (the[]) spanned.getSpans(0, charSequence5.length(), the.class);
            if (theVarArr != null && theVarArr.length > 0) {
                for (the theVar : theVarArr) {
                    int spanStart = spanned.getSpanStart(theVar);
                    int spanEnd = spanned.getSpanEnd(theVar);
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
                        e(theVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            k3f[] k3fVarArr = (k3f[]) spanned.getSpans(0, charSequenceArr[0].length(), k3f.class);
            if (k3fVarArr != null && k3fVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < k3fVarArr.length; i16++) {
                    TLRPC.TL_inputMessageEntityMentionName tL_inputMessageEntityMentionName = new TLRPC.TL_inputMessageEntityMentionName();
                    gj7 messagesController = getMessagesController();
                    tL_inputMessageEntityMentionName.user_id = messagesController.u1(messagesController.b2(Utilities.B(k3fVarArr[i16].getURL())));
                    tL_inputMessageEntityMentionName.offset = spanned.getSpanStart(k3fVarArr[i16]);
                    tL_inputMessageEntityMentionName.length = Math.min(spanned.getSpanEnd(k3fVarArr[i16]), charSequenceArr[0].length()) - tL_inputMessageEntityMentionName.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        tL_inputMessageEntityMentionName.length--;
                    }
                    arrayList.add(tL_inputMessageEntityMentionName);
                }
            }
            j3f[] j3fVarArr = (j3f[]) spanned.getSpans(0, charSequenceArr[0].length(), j3f.class);
            if (j3fVarArr != null && j3fVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < j3fVarArr.length; i17++) {
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = spanned.getSpanStart(j3fVarArr[i17]);
                    tL_messageEntityTextUrl.length = Math.min(spanned.getSpanEnd(j3fVarArr[i17]), charSequenceArr[0].length()) - tL_messageEntityTextUrl.offset;
                    tL_messageEntityTextUrl.url = j3fVarArr[i17].getURL();
                    arrayList.add(tL_messageEntityTextUrl);
                    she sheVar = j3fVarArr[i17].a;
                    if (sheVar != null) {
                        int i18 = sheVar.a;
                        int i19 = tL_messageEntityTextUrl.offset;
                        e(i18, i19, tL_messageEntityTextUrl.length + i19, arrayList);
                    }
                }
            }
            nn[] nnVarArr = (nn[]) spanned.getSpans(0, charSequenceArr[0].length(), nn.class);
            if (nnVarArr != null && nnVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (nn nnVar : nnVarArr) {
                    if (nnVar != null) {
                        try {
                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                            tL_messageEntityCustomEmoji.offset = spanned.getSpanStart(nnVar);
                            tL_messageEntityCustomEmoji.length = Math.min(spanned.getSpanEnd(nnVar), charSequenceArr[0].length()) - tL_messageEntityCustomEmoji.offset;
                            tL_messageEntityCustomEmoji.document_id = nnVar.getDocumentId();
                            tL_messageEntityCustomEmoji.document = nnVar.document;
                            arrayList.add(tL_messageEntityCustomEmoji);
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                }
            }
            cm2[] cm2VarArr = (cm2[]) spanned.getSpans(0, charSequenceArr[0].length(), cm2.class);
            if (cm2VarArr != null && cm2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (cm2 cm2Var : cm2VarArr) {
                    if (cm2Var != null) {
                        try {
                            TLRPC.TL_messageEntityPre tL_messageEntityPre2 = new TLRPC.TL_messageEntityPre();
                            tL_messageEntityPre2.offset = spanned.getSpanStart(cm2Var);
                            tL_messageEntityPre2.length = Math.min(spanned.getSpanEnd(cm2Var), charSequenceArr[0].length()) - tL_messageEntityPre2.offset;
                            tL_messageEntityPre2.language = cm2Var.a;
                            arrayList.add(tL_messageEntityPre2);
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                        }
                    }
                }
            }
            fa9[] fa9VarArr = (fa9[]) spanned.getSpans(0, charSequenceArr[0].length(), fa9.class);
            if (fa9VarArr != null && fa9VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (fa9 fa9Var : fa9VarArr) {
                    if (fa9Var != null) {
                        try {
                            TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
                            tL_messageEntityBlockquote.offset = spanned.getSpanStart(fa9Var);
                            tL_messageEntityBlockquote.length = Math.min(spanned.getSpanEnd(fa9Var), charSequenceArr[0].length()) - tL_messageEntityBlockquote.offset;
                            tL_messageEntityBlockquote.collapsed = fa9Var.e;
                            arrayList.add(tL_messageEntityBlockquote);
                        } catch (Exception e4) {
                            tg4.g(e4, true);
                        }
                    }
                }
            }
            gt4[] gt4VarArr = (gt4[]) spanned.getSpans(0, charSequenceArr[0].length(), gt4.class);
            if (gt4VarArr != null && gt4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (gt4 gt4Var : gt4VarArr) {
                    if (gt4Var != null) {
                        try {
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.offset = spanned.getSpanStart(gt4Var);
                            tL_messageEntityFormattedDate.length = Math.min(spanned.getSpanEnd(gt4Var), charSequenceArr[0].length()) - tL_messageEntityFormattedDate.offset;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = gt4Var.b;
                            tL_messageEntityFormattedDate.relative = tL_messageEntityFormattedDate2.relative;
                            tL_messageEntityFormattedDate.short_time = tL_messageEntityFormattedDate2.short_time;
                            tL_messageEntityFormattedDate.long_time = tL_messageEntityFormattedDate2.long_time;
                            tL_messageEntityFormattedDate.long_date = tL_messageEntityFormattedDate2.long_date;
                            tL_messageEntityFormattedDate.short_date = tL_messageEntityFormattedDate2.short_date;
                            tL_messageEntityFormattedDate.day_of_week = tL_messageEntityFormattedDate2.day_of_week;
                            tL_messageEntityFormattedDate.date = tL_messageEntityFormattedDate2.date;
                            arrayList.add(tL_messageEntityFormattedDate);
                        } catch (Exception e5) {
                            tg4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                nm.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i20 = 0; i20 < uRLSpanArr.length; i20++) {
                        URLSpan uRLSpan = uRLSpanArr[i20];
                        if (!(uRLSpan instanceof j3f) && !(uRLSpan instanceof k3f) && !(uRLSpan instanceof gt4)) {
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
                        i = (nm.D1(start, end, i21, messageEntity2.length + i21) && ((messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityTonAddress) || (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            tg4.g(th, true);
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
            charSequence6 = m1(m1(m1(charSequence6, X1, arrayList, new ji6((byte) 13)), Y1, arrayList, new ji6((byte) 14)), Z1, arrayList, new ji6((byte) 15));
            if (z) {
                charSequence6 = m1(charSequence6, a2, arrayList, new ji6((byte) 16));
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
    /* JADX WARN: Type inference failed for: r0v9, types: [org.telegram.tgnet.TLMethod, oyd] */
    /* JADX WARN: Type inference failed for: r1v3, types: [i0e, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [i0e, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, boolean z2, boolean z3, int i) {
        ?? i0eVar;
        szd szdVar;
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
            getMessagesStorage().a.b(new ey6(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).e4;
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
            xzd xzdVar = new xzd();
            xzdVar.hash = q(yv7.d3, this.m0);
            getConnectionsManager().sendRequest(xzdVar, new qx6(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? oydVar = new oyd();
            oydVar.hash = q(yv7.d3, arrayListArr[i]);
            szdVar = oydVar;
        } else {
            if (i == 3) {
                i0eVar = new i0e();
                i0eVar.emoticon = "👋".concat(nz3.c("⭐"));
                i0eVar.hash = q(yv7.d3, arrayListArr[i]);
            } else if (i == 7) {
                i0eVar = new i0e();
                i0eVar.emoticon = "📂".concat(nz3.c("⭐"));
                i0eVar.hash = q(yv7.d3, arrayListArr[i]);
            } else {
                szd szdVar2 = new szd();
                szdVar2.hash = q(yv7.d3, arrayListArr[i]);
                szdVar2.attached = i == 1;
                szdVar = szdVar2;
            }
            szdVar = i0eVar;
        }
        getConnectionsManager().sendRequest(szdVar, new qx6(this, i, b3));
    }

    public final void Z1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
            return;
        }
        byte b = 4;
        getMessagesStorage().a.b(new ov6(this, tL_messages_stickerSet, b));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new fy6(this, b));
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            TLRPC.StickerSet stickerSet = ((rrc) arrayListArr[0].get(i)).set;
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
    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, wne r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy6.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, wne):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        long j = tL_messages_stickerSet.set.id;
        xo6 xo6Var = this.M;
        if (xo6Var.h(j) < 0) {
            String str = tL_messages_stickerSet.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            int i = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, tL_messages_stickerSet);
            xo6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            this.N.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
            concurrentHashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
            xo6 xo6Var2 = new xo6();
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                xo6Var2.k(document.id, document);
            }
            for (int i4 = 0; i4 < tL_messages_stickerSet.packs.size(); i4++) {
                qrc qrcVar = tL_messages_stickerSet.packs.get(i4);
                String replace = qrcVar.emoticon.replace("️", "");
                qrcVar.emoticon = replace;
                ArrayList arrayList = (ArrayList) this.h0.get(replace);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.h0.put(qrcVar.emoticon, arrayList);
                }
                for (int i5 = 0; i5 < qrcVar.documents.size(); i5++) {
                    Long l = qrcVar.documents.get(i5);
                    if (this.g0.h(l.longValue()) < 0) {
                        this.g0.k(l.longValue(), qrcVar.emoticon);
                    }
                    TLRPC.Document document2 = (TLRPC.Document) xo6Var2.f(l.longValue());
                    if (document2 != null) {
                        arrayList.add(document2);
                    }
                }
            }
            this.b0[i] = t(arrayListArr[i]);
            getNotificationCenter().k(yv7.z0, Integer.valueOf(i), Boolean.TRUE);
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
        jzb jzbVar;
        SharedPreferences l = mq1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
        jzb jzbVar2 = null;
        String string = l.getString("restrictedstatuses", null);
        long j = l.getLong("restrictedstatuses_last_check", 0L);
        byte b = 1;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                jzbVar = (jzb) izb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    this.S1 = jzbVar;
                } catch (Throwable th2) {
                    th = th2;
                    tg4.g(th, true);
                    jzbVar2 = jzbVar;
                    if (jzbVar2 != null) {
                    }
                    nkd nkdVar = new nkd();
                    if (jzbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(nkdVar, new rv6(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                jzbVar = null;
            }
            jzbVar2 = jzbVar;
        }
        if (jzbVar2 != null || System.currentTimeMillis() - j > 86400000) {
            nkd nkdVar2 = new nkd();
            if (jzbVar2 != null) {
                nkdVar2.hash = jzbVar2.hash;
            }
            getConnectionsManager().sendRequest(nkdVar2, new rv6(this, l, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final qzc qzcVar, final tub tubVar, final boolean z2, final id9 id9Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        qzc qzcVar2;
        tub tubVar2;
        id9 id9Var2;
        SparseArray[] sparseArrayArr;
        int i6;
        boolean z4;
        final String str3;
        final int i7;
        final int i8;
        pdd pddVar;
        int j1;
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
                getNotificationCenter().k(yv7.L0, Integer.valueOf(i));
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
            int i9 = yv7.J0;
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
                xa7 xa7Var = (xa7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(xa7Var.j1()), Integer.valueOf(f0()), Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                xa7 xa7Var2 = (xa7) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(xa7Var2.j1()), Integer.valueOf(f0()), Long.valueOf(xa7.E0(xa7Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str4 = this.h1;
            xa7 xa7Var3 = (xa7) h50.g(1, arrayList);
            if (xa7.E0(xa7Var3.k) != j || zArr[0]) {
                j1 = xa7.E0(xa7Var3.k) == j3 ? xa7Var3.j1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                j1 = xa7Var3.j1();
                j8 = j;
            }
            j6 = j8;
            i4 = j1;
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
                    qzcVar2 = qzcVar;
                    tubVar2 = tubVar;
                    id9Var2 = id9Var;
                    sparseArrayArr = sparseArrayArr2;
                } else {
                    if (j3 != j5) {
                        p5c n1 = getMessagesController().n1(j3);
                        final n2e n2eVar = new n2e();
                        n2eVar.peer = n1;
                        this.R0 = j3;
                        int i12 = i5;
                        n2eVar.limit = i12;
                        n2eVar.q = str2;
                        if (qzcVar != null) {
                            n2eVar.from_id = gj7.q1(qzcVar);
                            n2eVar.flags |= i12;
                        } else if (tubVar != null) {
                            n2eVar.from_id = gj7.o1(tubVar);
                            n2eVar.flags |= i12;
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().F2(j6)) {
                                n2eVar.saved_peer_id = getMessagesController().n1(j4);
                                n2eVar.flags |= 4;
                            } else {
                                n2eVar.top_msg_id = (int) j4;
                                n2eVar.flags |= 2;
                            }
                        }
                        if (id9Var != null) {
                            n2eVar.saved_reaction.add(id9Var.g());
                            n2eVar.flags |= 8;
                        }
                        n2eVar.filter = new bgc((byte) 2);
                        this.Q0 = getConnectionsManager().sendRequest(n2eVar, new RequestDelegate() { // from class: ux6
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                final sy6 sy6Var = sy6.this;
                                final long j9 = j3;
                                final n2e n2eVar2 = n2eVar;
                                final long j10 = j;
                                final int i13 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final qzc qzcVar3 = qzcVar;
                                final tub tubVar3 = tubVar;
                                final boolean z6 = z2;
                                final id9 id9Var3 = id9Var;
                                nm.h3(new Runnable() { // from class: cw6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        sy6 sy6Var2 = sy6.this;
                                        int[] iArr2 = sy6Var2.a1;
                                        boolean[] zArr2 = sy6Var2.b1;
                                        long j12 = sy6Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            sy6Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            n2e n2eVar3 = n2eVar2;
                                            long j14 = j10;
                                            int i14 = i13;
                                            byte b3 = b;
                                            long j15 = j11;
                                            qzc qzcVar4 = qzcVar3;
                                            tub tubVar4 = tubVar3;
                                            boolean z7 = z6;
                                            id9 id9Var4 = id9Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                sy6Var2.b2(n2eVar3.q, j14, j13, i14, b3, j15, true, qzcVar4, tubVar4, z7, id9Var4);
                                            } else {
                                                pcd pcdVar = (pcd) tLObject2;
                                                zArr2[1] = pcdVar.messages.isEmpty();
                                                iArr2[1] = pcdVar instanceof tcd ? pcdVar.count : pcdVar.messages.size();
                                                sy6Var2.b2(n2eVar3.q, j14, j13, i14, b3, j15, true, qzcVar4, tubVar4, z7, id9Var4);
                                            }
                                        }
                                    }
                                });
                            }
                        }, 2);
                        return;
                    }
                    j7 = j;
                    qzcVar2 = qzcVar;
                    tubVar2 = tubVar;
                    id9Var2 = id9Var;
                    sparseArrayArr = sparseArrayArr2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final n2e n2eVar2 = new n2e();
                n2eVar2.peer = getMessagesController().n1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = qzcVar2;
                this.Y0 = tubVar2;
                this.S0 = j4;
                this.U0 = id9Var2;
                n2eVar2.limit = 21;
                n2eVar2.q = str2 == null ? str2 : "";
                n2eVar2.offset_id = i4;
                if (qzcVar2 == null) {
                    n2eVar2.from_id = gj7.q1(qzcVar2);
                    n2eVar2.flags |= 1;
                } else if (tubVar2 != null) {
                    n2eVar2.from_id = gj7.o1(tubVar2);
                    n2eVar2.flags |= 1;
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || id9Var2 == null || !z5) {
                    str3 = str2;
                    i7 = i6;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    gj7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    xo6 xo6Var = messagesController.Y4;
                    if (xo6Var != null && (pddVar = (pdd) xo6Var.f(j9)) != null) {
                        for (int i13 = 0; i13 < pddVar.tags.size(); i13++) {
                            if (id9Var2.f(pddVar.tags.get(i13).reaction)) {
                                i8 = pddVar.tags.get(i13).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(n2eVar2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    xl7 messagesStorage = getMessagesStorage();
                    TLRPC.Reaction g = id9Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    a8f a8fVar = new a8f() { // from class: vx6
                        @Override // a8f
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            sy6 sy6Var = sy6.this;
                            if (i7 == sy6Var.V0) {
                                sy6Var.l1 = arrayList3.size() == i8;
                                sy6Var.k1 = false;
                                sy6Var.getMessagesController().q4(arrayList4, true);
                                sy6Var.getMessagesController().j4(arrayList5, true);
                                cn.g(sy6Var.currentAccount).d(arrayList6);
                                sy6Var.e1 = arrayList3;
                                sy6Var.o2();
                                sy6Var.getNotificationCenter().k(yv7.J0, Integer.valueOf(i), 0, Integer.valueOf(sy6Var.f0()), Long.valueOf(j), Integer.valueOf(sy6Var.i1), Integer.valueOf(sy6Var.l0()), Boolean.TRUE);
                            }
                        }
                    };
                    is3 is3Var = messagesStorage.a;
                    String str5 = str2;
                    hl7 hl7Var = new hl7(messagesStorage, str5, j10, g, yv7.W4, size, true, a8fVar);
                    str3 = str5;
                    is3Var.b(hl7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().F2(j6)) {
                        n2eVar2.saved_peer_id = getMessagesController().n1(this.S0);
                        n2eVar2.flags |= 4;
                    } else {
                        n2eVar2.top_msg_id = (int) this.S0;
                        n2eVar2.flags |= 2;
                    }
                }
                if (id9Var != null) {
                    n2eVar2.saved_reaction.add(id9Var.g());
                    n2eVar2.flags |= 8;
                }
                n2eVar2.filter = new bgc((byte) 2);
                this.h1 = str3;
                final int i14 = i7;
                final qzc qzcVar3 = qzcVar2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(n2eVar2, new RequestDelegate() { // from class: xx6
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                        final ArrayList arrayList3 = new ArrayList();
                        final sy6 sy6Var = sy6.this;
                        final n2e n2eVar3 = n2eVar2;
                        boolean z8 = z6;
                        if (tL_error == null) {
                            pcd pcdVar = (pcd) tLObject;
                            int min = Math.min(pcdVar.messages.size(), n2eVar3.limit - 1);
                            int i15 = 0;
                            while (i15 < min) {
                                boolean z9 = z8;
                                xa7 xa7Var4 = new xa7(sy6Var.currentAccount, pcdVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (xa7Var4.K2()) {
                                    xa7Var4.V2 = true;
                                }
                                xa7Var4.Z5(str3, !z7);
                                arrayList3.add(xa7Var4);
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
                        final qzc qzcVar4 = qzcVar3;
                        final tub tubVar3 = tubVar;
                        nm.h3(new Runnable() { // from class: ky6
                            @Override // java.lang.Runnable
                            public final void run() {
                                final sy6 sy6Var2 = sy6.this;
                                if (i16 == sy6Var2.V0) {
                                    sy6Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        sy6Var2.j1 = false;
                                    }
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 != null) {
                                        final pcd pcdVar2 = (pcd) tLObject2;
                                        int i18 = 0;
                                        while (i18 < pcdVar2.messages.size()) {
                                            TLRPC.Message message = pcdVar2.messages.get(i18);
                                            if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof ycc)) {
                                                pcdVar2.messages.remove(i18);
                                                i18--;
                                            }
                                            i18++;
                                        }
                                        sy6Var2.getMessagesStorage().r1(pcdVar2.users, pcdVar2.chats, true, true);
                                        sy6Var2.getMessagesController().q4(pcdVar2.users, false);
                                        sy6Var2.getMessagesController().j4(pcdVar2.chats, false);
                                        final n2e n2eVar4 = n2eVar3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i19 = i17;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final qzc qzcVar5 = qzcVar4;
                                        final tub tubVar4 = tubVar3;
                                        Runnable runnable = new Runnable() { // from class: zw6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                sy6 sy6Var3 = sy6.this;
                                                boolean[] zArr2 = sy6Var3.b1;
                                                int[] iArr2 = sy6Var3.a1;
                                                ArrayList arrayList5 = sy6Var3.c1;
                                                SparseArray[] sparseArrayArr3 = sy6Var3.f1;
                                                ArrayList arrayList6 = sy6Var3.d1;
                                                n2e n2eVar5 = n2eVar4;
                                                int i20 = n2eVar5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i21 = i19;
                                                boolean z15 = true;
                                                if (i20 == 0 && j21 == j22) {
                                                    sy6Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr3[0].clear();
                                                    sparseArrayArr3[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    sy6Var3.getNotificationCenter().k(yv7.L0, Integer.valueOf(i21));
                                                } else {
                                                    j20 = j22;
                                                }
                                                pcd pcdVar3 = pcdVar2;
                                                int min2 = Math.min(pcdVar3.messages.size(), n2eVar5.limit - 1);
                                                int i22 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i22 >= min2) {
                                                        break;
                                                    }
                                                    xa7 xa7Var5 = (xa7) arrayList4.get(i22);
                                                    arrayList6.add(xa7Var5);
                                                    int i23 = min2;
                                                    sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(xa7Var5.j1(), xa7Var5);
                                                    i22++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i23;
                                                    sparseArrayArr3 = sparseArrayArr3;
                                                }
                                                sy6Var3.o2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = pcdVar3.messages.size() < n2eVar5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((pcdVar3 instanceof tcd) || (pcdVar3 instanceof qcd)) ? pcdVar3.count : pcdVar3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i24 = yv7.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    yv7 notificationCenter = sy6Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i21);
                                                    Integer valueOf2 = Integer.valueOf(sy6Var3.f0());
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
                                                    if (sy6Var3.i1 >= arrayList5.size()) {
                                                        sy6Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    xa7 xa7Var6 = (xa7) arrayList5.get(sy6Var3.i1);
                                                    yv7 notificationCenter2 = sy6Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i21);
                                                    Integer valueOf5 = Integer.valueOf(xa7Var6.j1());
                                                    Integer valueOf6 = Integer.valueOf(sy6Var3.f0());
                                                    Long valueOf7 = Long.valueOf(xa7.E0(xa7Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(sy6Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(sy6Var3.l0());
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
                                                    yv7 notificationCenter3 = sy6Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i21);
                                                    Integer valueOf12 = Integer.valueOf(sy6Var3.f0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(sy6Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(sy6Var3.l0());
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
                                                    sy6Var3.b2(sy6Var3.h1, j20, j23, i21, 0, j19, true, qzcVar5, tubVar4, z17, sy6Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            sy6Var2.a1(arrayList4, j17, 0, sy6Var2.S0, runnable, i19, null);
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
        qzcVar2 = qzcVar;
        tubVar2 = tubVar;
        id9Var2 = id9Var;
        sparseArrayArr = sparseArrayArr2;
        final n2e n2eVar22 = new n2e();
        n2eVar22.peer = getMessagesController().n1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = qzcVar2;
        this.Y0 = tubVar2;
        this.S0 = j4;
        this.U0 = id9Var2;
        n2eVar22.limit = 21;
        n2eVar22.q = str2 == null ? str2 : "";
        n2eVar22.offset_id = i4;
        if (qzcVar2 == null) {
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
        if (id9Var != null) {
        }
        n2eVar22.filter = new bgc((byte) 2);
        this.h1 = str3;
        final int i142 = i7;
        final qzc qzcVar32 = qzcVar2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(n2eVar22, new RequestDelegate() { // from class: xx6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ArrayList arrayList3 = new ArrayList();
                final sy6 sy6Var = sy6.this;
                final n2e n2eVar3 = n2eVar22;
                boolean z8 = z62;
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    int min = Math.min(pcdVar.messages.size(), n2eVar3.limit - 1);
                    int i15 = 0;
                    while (i15 < min) {
                        boolean z9 = z8;
                        xa7 xa7Var4 = new xa7(sy6Var.currentAccount, pcdVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (xa7Var4.K2()) {
                            xa7Var4.V2 = true;
                        }
                        xa7Var4.Z5(str3, !z72);
                        arrayList3.add(xa7Var4);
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
                final qzc qzcVar4 = qzcVar32;
                final tub tubVar3 = tubVar;
                nm.h3(new Runnable() { // from class: ky6
                    @Override // java.lang.Runnable
                    public final void run() {
                        final sy6 sy6Var2 = sy6.this;
                        if (i16 == sy6Var2.V0) {
                            sy6Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                sy6Var2.j1 = false;
                            }
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 != null) {
                                final pcd pcdVar2 = (pcd) tLObject2;
                                int i18 = 0;
                                while (i18 < pcdVar2.messages.size()) {
                                    TLRPC.Message message = pcdVar2.messages.get(i18);
                                    if ((message instanceof TLRPC.TL_messageEmpty) || (message.action instanceof ycc)) {
                                        pcdVar2.messages.remove(i18);
                                        i18--;
                                    }
                                    i18++;
                                }
                                sy6Var2.getMessagesStorage().r1(pcdVar2.users, pcdVar2.chats, true, true);
                                sy6Var2.getMessagesController().q4(pcdVar2.users, false);
                                sy6Var2.getMessagesController().j4(pcdVar2.chats, false);
                                final n2e n2eVar4 = n2eVar3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i19 = i17;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final qzc qzcVar5 = qzcVar4;
                                final tub tubVar4 = tubVar3;
                                Runnable runnable = new Runnable() { // from class: zw6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        sy6 sy6Var3 = sy6.this;
                                        boolean[] zArr2 = sy6Var3.b1;
                                        int[] iArr2 = sy6Var3.a1;
                                        ArrayList arrayList5 = sy6Var3.c1;
                                        SparseArray[] sparseArrayArr3 = sy6Var3.f1;
                                        ArrayList arrayList6 = sy6Var3.d1;
                                        n2e n2eVar5 = n2eVar4;
                                        int i20 = n2eVar5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i21 = i19;
                                        boolean z15 = true;
                                        if (i20 == 0 && j21 == j22) {
                                            sy6Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr3[0].clear();
                                            sparseArrayArr3[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            sy6Var3.getNotificationCenter().k(yv7.L0, Integer.valueOf(i21));
                                        } else {
                                            j20 = j22;
                                        }
                                        pcd pcdVar3 = pcdVar2;
                                        int min2 = Math.min(pcdVar3.messages.size(), n2eVar5.limit - 1);
                                        int i22 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i22 >= min2) {
                                                break;
                                            }
                                            xa7 xa7Var5 = (xa7) arrayList4.get(i22);
                                            arrayList6.add(xa7Var5);
                                            int i23 = min2;
                                            sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(xa7Var5.j1(), xa7Var5);
                                            i22++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i23;
                                            sparseArrayArr3 = sparseArrayArr3;
                                        }
                                        sy6Var3.o2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = pcdVar3.messages.size() < n2eVar5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((pcdVar3 instanceof tcd) || (pcdVar3 instanceof qcd)) ? pcdVar3.count : pcdVar3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i24 = yv7.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            yv7 notificationCenter = sy6Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i21);
                                            Integer valueOf2 = Integer.valueOf(sy6Var3.f0());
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
                                            if (sy6Var3.i1 >= arrayList5.size()) {
                                                sy6Var3.i1 = arrayList5.size() - 1;
                                            }
                                            xa7 xa7Var6 = (xa7) arrayList5.get(sy6Var3.i1);
                                            yv7 notificationCenter2 = sy6Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i21);
                                            Integer valueOf5 = Integer.valueOf(xa7Var6.j1());
                                            Integer valueOf6 = Integer.valueOf(sy6Var3.f0());
                                            Long valueOf7 = Long.valueOf(xa7.E0(xa7Var6.k));
                                            Integer valueOf8 = Integer.valueOf(sy6Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(sy6Var3.l0());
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
                                            yv7 notificationCenter3 = sy6Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i21);
                                            Integer valueOf12 = Integer.valueOf(sy6Var3.f0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(sy6Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(sy6Var3.l0());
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
                                            sy6Var3.b2(sy6Var3.h1, j20, j23, i21, 0, j19, true, qzcVar5, tubVar4, z17, sy6Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    sy6Var2.a1(arrayList4, j17, 0, sy6Var2.S0, runnable, i19, null);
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
        if ((this.m0.size() > getMessagesController().r4.j1.f() && !b6f.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.k1.f()) {
            getMessagesStorage().a.b(new vv6(this, (TLRPC.Document) rh4.n(1, this.m0), (byte) 1));
            if (z) {
                nm.h3(new av6(document, (byte) 3));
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
            SharedPreferences l = mq1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(X0(l));
            this.N1 = true;
            this.O1 = true;
            xxd xxdVar = new xxd();
            xxdVar.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(xxdVar, new rv6(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(boolean z, String str, d8f d8fVar) {
        r2e r2eVar;
        if (z) {
            p2e p2eVar = new p2e();
            p2eVar.q = str;
            r2eVar = p2eVar;
        } else {
            r2e r2eVar2 = new r2e();
            r2eVar2.q = str;
            r2eVar = r2eVar2;
        }
        getConnectionsManager().sendRequestTyped(r2eVar, new lc((byte) 0), new b15(d8fVar, (byte) 1));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        byte b = 0;
        if (i != 3) {
            if (xa7.G4(document) || xa7.V2(document, true)) {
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
                byte b3 = 6;
                int i6 = yv7.Y4;
                if (i == 2) {
                    if (z) {
                        yv7.e().k(i6, 0, document, 4);
                    } else {
                        yv7.e().k(i6, 0, document, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    fxd fxdVar = new fxd();
                    i3c i3cVar = new i3c(b);
                    fxdVar.id = i3cVar;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    i3cVar.file_reference = bArr;
                    if (bArr == null) {
                        i3cVar.file_reference = new byte[0];
                    }
                    fxdVar.unfave = z;
                    getConnectionsManager().sendRequest(fxdVar, new me5(this, obj, fxdVar, (byte) 11));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        yv7.e().k(i6, 0, document, 3);
                        m2e m2eVar = new m2e();
                        i3c i3cVar2 = new i3c(b);
                        m2eVar.id = i3cVar2;
                        i3cVar2.id = document.id;
                        i3cVar2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        i3cVar2.file_reference = bArr2;
                        if (bArr2 == null) {
                            i3cVar2.file_reference = new byte[0];
                        }
                        m2eVar.unsave = true;
                        getConnectionsManager().sendRequest(m2eVar, new me5(this, obj, m2eVar, (byte) 12));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new kg4(this, i, z ? document : (TLRPC.Document) rh4.n(1, arrayListArr[i]), b3));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(yv7.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final qy6 d2(boolean z, String str, String str2, d8f d8fVar, boolean z2) {
        qy6 qy6Var = new qy6(str, str2, z);
        ry6 ry6Var = (ry6) this.W1.get(qy6Var);
        if (ry6Var == null || (ry6Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(qy6Var)) {
                hashMap.put(qy6Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new yu((Object) this, (Object) qy6Var, (Object) ry6Var, (Object) d8fVar, (byte) 15), false);
                return qy6Var;
            }
        }
        if (ry6Var != null) {
            d8fVar.a(ry6Var.a);
            return qy6Var;
        }
        d8fVar.a(new ArrayList());
        return qy6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, boolean z, boolean z2, boolean z3, d8f d8fVar) {
        long j;
        xyd xydVar;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new rt1(this, i, z2, d8fVar);
                return;
            } else {
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (d8fVar != null) {
                    d8fVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new lb5((Object) this, i, (Object) d8fVar, (byte) 8));
            return;
        }
        if (i == 3 || i == 6) {
            char c = i != 6 ? (char) 0 : (char) 1;
            z9d z9dVar = new z9d();
            z9dVar.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                z9dVar.sets.add(((rrc) arrayListArr[c].get(i3)).set);
            }
            u1(i, z9dVar, new gp0(d8fVar, b));
            return;
        }
        if (i == 4) {
            h0e h0eVar = new h0e();
            h0eVar.stickerset = new y7c();
            getConnectionsManager().sendRequest(h0eVar, new uh7((Object) this, i, (Object) d8fVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            ixd ixdVar = new ixd();
            j = z2 ? 0L : jArr[i];
            ixdVar.hash = j;
            xydVar = ixdVar;
        } else if (i == 5) {
            iyd iydVar = new iyd();
            j = z2 ? 0L : jArr[i];
            iydVar.hash = j;
            xydVar = iydVar;
        } else {
            xyd xydVar2 = new xyd();
            j = z2 ? 0L : jArr[i];
            xydVar2.hash = j;
            xydVar = xydVar2;
        }
        getConnectionsManager().sendRequest(xydVar, new yh((Object) this, i, (Object) d8fVar, j, (byte) 3));
    }

    public final void e2(String str) {
        gj7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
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
                getMessagesStorage().a.b(new zv6(this, str, z, (byte) 1));
                return;
            }
            h0e h0eVar = new h0e();
            if (Objects.equals(getUserConfig().f0, str)) {
                h0eVar.stickerset = new g8c();
            } else if (z) {
                z7c z7cVar = new z7c();
                z7cVar.emoticon = str;
                h0eVar.stickerset = z7cVar;
            } else {
                h8c h8cVar = new h8c();
                h8cVar.short_name = str;
                h0eVar.stickerset = h8cVar;
            }
            getConnectionsManager().sendRequest(h0eVar, new lk1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        ny6 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || fj3.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: cx6
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    sy6 sy6Var;
                    int i6 = i3;
                    long j5 = j3;
                    sy6 sy6Var2 = sy6.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = sy6Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = sy6Var2.getMessagesStorage().b;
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
                        if (i4 == -1 && fj3.B(j6)) {
                            SQLiteCursor queryFinalized2 = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                sy6Var2.M1(b, i7, j6, j4);
                                sy6Var = sy6Var2;
                            } else {
                                j4 = j5;
                                sy6Var = sy6Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            sy6Var = sy6Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        nm.h3(new ow6(sy6Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        tg4.g(e, z2);
                    }
                }
            });
            return;
        }
        c0e c0eVar = new c0e();
        if (i == 0) {
            c0eVar.filters.add(new ggc());
        } else if (i == 1) {
            c0eVar.filters.add(new cgc());
        } else if (i == 2) {
            c0eVar.filters.add(new jgc());
        } else if (i == 3) {
            c0eVar.filters.add(new kgc());
        } else if (i == 4) {
            c0eVar.filters.add(new egc());
        } else if (i == 5) {
            c0eVar.filters.add(new dgc());
        } else if (i == 8) {
            c0eVar.filters.add(new igc());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                c0eVar.saved_peer_id = getMessagesController().n1(j3);
                c0eVar.flags |= 4;
            } else {
                c0eVar.top_msg_id = (int) j3;
                c0eVar.flags |= 1;
            }
        }
        c0eVar.peer = getMessagesController().n1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(c0eVar, new RequestDelegate() { // from class: uv6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    nm.h3(new ow6(sy6.this, j, false, ((rdd) vector.objects.get(0)).count, i, 0, j3, i3));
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
        getNotificationCenter().k(z ? yv7.C0 : yv7.B0, new Object[0]);
        L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new f1e(), new ag1((byte) 2));
        }
    }

    public final void g2(cg0 cg0Var, String str, String str2, String str3) {
        h8c h8cVar = new h8c();
        h8cVar.short_name = str;
        e0(this.currentAccount).n0(h8cVar, 0, false, false, new sh7(str2, cg0Var, str3, (byte) 29));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new n50((ph0) this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            f1e f1eVar = new f1e();
            f1eVar.id.add(Long.valueOf(j));
            getConnectionsManager().sendRequest(f1eVar, new ag1((byte) 2));
            nm.i3(new rw6(this, j, (byte) 1), 1000L);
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
        ny6 V = V(j, j3);
        if (V == null || V.c == z) {
            return;
        }
        V.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
    }

    public final Integer j0(boolean z) {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        ArrayList<dkc> arrayList;
        double d;
        int i;
        double d3;
        ix8 ix8Var;
        hx8 hx8Var;
        hx8 hx8Var2;
        double d4;
        int i3;
        ix8 ix8Var2;
        hx8 hx8Var3;
        if ((z && (!ck0.h().j() || ck0.h().e == null)) || (tL_help_premiumPromo = this.H) == null) {
            return null;
        }
        ArrayList<dkc> arrayList2 = tL_help_premiumPromo.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            dkc dkcVar = arrayList2.get(i5);
            i5++;
            dkc dkcVar2 = dkcVar;
            if (!z) {
                hx8Var2 = null;
                if (dkcVar2.months == 1) {
                    if (y21.b()) {
                    }
                    d4 = dkcVar2.amount;
                    i3 = dkcVar2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (dkcVar2.current) {
                hx8Var2 = null;
                if (Objects.equals(dkcVar2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), ck0.h().e)) {
                    if (!y21.b() || (ix8Var2 = ck0.l) == null) {
                        d4 = dkcVar2.amount;
                        i3 = dkcVar2.months;
                    } else {
                        ArrayList arrayList3 = ix8Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                hx8Var3 = hx8Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            hx8Var3 = (hx8) obj;
                            String str = ((gx8) hx8Var3.b.a.get(0)).d;
                            int i7 = dkcVar2.months;
                            if (i7 != 12) {
                                Locale locale = Locale.ROOT;
                                if (str.equals("P" + i7 + "M")) {
                                    break;
                                }
                            } else if (str.equals("P1Y")) {
                                break;
                            }
                        }
                        if (hx8Var3 == null) {
                            d4 = dkcVar2.amount;
                            i3 = dkcVar2.months;
                        } else {
                            d4 = ((gx8) hx8Var3.b.a.get(0)).b;
                            i3 = dkcVar2.months;
                        }
                    }
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<dkc> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            dkc dkcVar3 = arrayList4.get(i9);
            i9++;
            dkc dkcVar4 = dkcVar3;
            if (z2 && dkcVar4.months == 12) {
                if (y21.b() || (ix8Var = ck0.l) == null) {
                    arrayList = arrayList4;
                    d = dkcVar4.amount;
                    i = dkcVar4.months;
                } else {
                    ArrayList arrayList5 = ix8Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            hx8Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        hx8Var = (hx8) obj2;
                        String str2 = ((gx8) hx8Var.b.a.get(i4)).d;
                        int i11 = dkcVar4.months;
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
                    if (hx8Var == null) {
                        d3 = dkcVar4.amount / dkcVar4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((gx8) hx8Var.b.a.get(0)).b;
                        i = dkcVar4.months;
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
                    getNotificationCenter().k(yv7.z0, Integer.valueOf(i), Boolean.FALSE);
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
        xo6 xo6Var = this.M;
        if (z4) {
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject;
            stickerSet = tL_messages_stickerSet2.set;
        } else {
            if (!(tLObject instanceof rrc)) {
                zx1.d(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
                return;
            }
            stickerSet = ((rrc) tLObject).set;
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
                            xo6Var.l(tL_messages_stickerSet4.set.id);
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
                xo6 xo6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) xo6Var2.f(stickerSet2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    l2(context, i, eVar, frameLayout, z, tLObject, stickerSet2, document, i7, false);
                } else {
                    nbb nbbVar = new nbb(context, tLObject, 1, i, document, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    j1(stickerSet2.id, true);
                    l41 l41Var = new l41(null, context, false);
                    final int i8 = i5;
                    final TLRPC.StickerSet stickerSet3 = stickerSet2;
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = tL_messages_stickerSet3;
                    l41Var.b = new Runnable() { // from class: ew6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sy6 sy6Var = sy6.this;
                            long[] jArr = sy6Var.b0;
                            ArrayList[] arrayListArr2 = sy6Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            TLRPC.StickerSet stickerSet4 = stickerSet3;
                            sy6Var.j1(stickerSet4.id, false);
                            stickerSet4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                            arrayList.add(i9, tL_messages_stickerSet6);
                            sy6Var.M.k(stickerSet4.id, tL_messages_stickerSet6);
                            sy6Var.N.k(stickerSet4.id, tL_messages_stickerSet6);
                            String str = stickerSet4.short_name;
                            if (str != null) {
                                sy6Var.R.put(str.toLowerCase(), tL_messages_stickerSet6);
                            }
                            sy6Var.X.l(stickerSet4.id);
                            long t2 = sy6.t(arrayListArr2[b]);
                            jArr[b] = t2;
                            sy6Var.O1(b, sy6Var.c0[b], t2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            sy6Var.getNotificationCenter().k(yv7.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: fw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            sy6.this.l2(context, i, eVar, frameLayout, z, tLObject, stickerSet3, document, i7, false);
                        }
                    };
                    i7 = i7;
                    l41Var.c = runnable3;
                    nbbVar.setButton(l41Var);
                    xo6Var2.k(stickerSet3.id, new av6(l41Var, (byte) 1));
                    if (frameLayout != null) {
                        n41.f(frameLayout, nbbVar, 2750).j();
                    } else {
                        n41.g(eVar, nbbVar, 2750).j();
                    }
                }
                getNotificationCenter().k(yv7.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) xo6Var.f(stickerSet.id);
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
        xo6 xo6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(yv7.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = mq1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
                    q1c a = q1c.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.B(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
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
        uu9 uu9Var = this.D0;
        ArrayList arrayList = uu9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((tu9) arrayList.get(i)).d && str.equals(((tu9) arrayList.get(i)).b)) {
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
                    if (((tu9) arrayList.get(i3)).d && str.equals(((tu9) arrayList.get(i3)).b)) {
                        ((tu9) arrayList.get(i3)).d = false;
                        ((tu9) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                uu9Var.h();
            }
        }
        if (z2) {
            yv7.f(uu9Var.c).k(yv7.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final int i3, final boolean z2) {
        f8c f8cVar = new f8c();
        f8cVar.access_hash = stickerSet.access_hash;
        long j = stickerSet.id;
        f8cVar.id = j;
        if (i == 0) {
            j1(j, true);
            d4e d4eVar = new d4e();
            d4eVar.stickerset = f8cVar;
            getConnectionsManager().sendRequest(d4eVar, new RequestDelegate() { // from class: yw6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    nm.h3(new kg4(sy6.this, stickerSet, i3, (byte) 8));
                }
            });
            return;
        }
        x0e x0eVar = new x0e();
        x0eVar.stickerset = f8cVar;
        x0eVar.archived = i == 1;
        i1(stickerSet.id, true);
        getConnectionsManager().sendRequest(x0eVar, new RequestDelegate() { // from class: xw6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                final sy6 sy6Var = sy6.this;
                final TLRPC.StickerSet stickerSet2 = stickerSet;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final TLRPC.Document document2 = document;
                nm.h3(new Runnable() { // from class: fx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        sy6 sy6Var2 = sy6.this;
                        xo6 xo6Var = sy6Var2.X;
                        TLRPC.StickerSet stickerSet3 = stickerSet2;
                        xo6Var.l(stickerSet3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof bed;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            sy6Var2.E1(eVar3, z3, b3, (bed) tLObject4);
                        }
                        sy6Var2.e1(b3, false, false, true, new px6(sy6Var2, stickerSet3, (byte) 0));
                        if (tL_error == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            TLRPC.Document document3 = document2;
                            if (frameLayout3 != null) {
                                n41.f(frameLayout3, new nbb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                n41.g(eVar3, new nbb(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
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
        tub O0;
        qzc b22;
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
                asa.p(a.b, arrayList);
                if (i3 >= 30) {
                    t6a.d(a.b.getSystemService(t6a.l())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            qzc qzcVar = null;
            if (fj3.B(j)) {
                TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
                if (c1 == null) {
                    return;
                } else {
                    b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
                }
            } else {
                if (!fj3.D(j)) {
                    if (fj3.y(j)) {
                        O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (qzcVar == null) {
                            m = i == 0 ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : i == i2 ? qzcVar.first_name : "";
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
            qzcVar = b22;
            O0 = null;
            if (qzcVar == null) {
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
            tg4.g(e, true);
        }
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        xo6 xo6Var = new xo6();
        for (int i = 0; i < arrayList2.size(); i++) {
            qzc qzcVar = (qzc) arrayList2.get(i);
            xo6Var.k(qzcVar.id, qzcVar);
        }
        xo6 xo6Var2 = new xo6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            tub tubVar = (tub) arrayList3.get(i3);
            xo6Var2.k(tubVar.id, tubVar);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            nm.h3(new uw6((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) xo6Var, (Object) xo6Var2, (byte) 0));
            return null;
        }
        nm.h3(new di((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
            if ((xa7.s1(message) instanceof TLRPC.TL_messageMediaDocument) || (xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                i4++;
            }
            xo6 xo6Var3 = xo6Var2;
            int i6 = i4;
            arrayList4.add(new xa7(this.currentAccount, message, xo6Var, xo6Var3, false, i6 < 30));
            i5++;
            xo6Var2 = xo6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_messages_stickerSet n0(final x7c x7cVar, final Integer num, final boolean z, boolean z2, final d8f d8fVar) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        String str;
        if (x7cVar != null) {
            boolean z3 = x7cVar instanceof f8c;
            if (z3) {
                long j = x7cVar.id;
                xo6 xo6Var = this.M;
                if (xo6Var.d(j)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) xo6Var.f(x7cVar.id);
                    if (tL_messages_stickerSet != null) {
                        if (!z2 && d8fVar != null) {
                            d8fVar.a(tL_messages_stickerSet);
                        }
                        return tL_messages_stickerSet;
                    }
                    final String z0 = z0(x7cVar);
                    HashSet hashSet = this.M0;
                    if (d8fVar != null || !hashSet.contains(z0)) {
                        hashSet.add(z0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: wx6
                                public final /* synthetic */ sy6 b;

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
                                            final sy6 sy6Var = this.b;
                                            final x7c x7cVar2 = x7cVar;
                                            try {
                                                sQLiteCursor = sy6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(x7cVar2.id));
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
                                                            tg4.g(th, true);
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
                                                            final byte b4 = 0;
                                                            final String str2 = z0;
                                                            final d8f d8fVar2 = d8fVar;
                                                            final boolean z4 = z;
                                                            nm.h3(new Runnable() { // from class: by6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    x7c x7cVar3 = x7cVar2;
                                                                    boolean z5 = z4;
                                                                    final d8f d8fVar3 = d8fVar2;
                                                                    final String str3 = str2;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final sy6 sy6Var2 = sy6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = sy6Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    sy6Var2.Q(x7cVar3, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet;
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            byte b8 = b6;
                                                                                            d8f d8fVar4 = d8fVar3;
                                                                                            String str4 = str3;
                                                                                            sy6 sy6Var3 = sy6Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar3 != null) {
                                                                                    d8fVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    sy6Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    sy6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = sy6Var2.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z5) {
                                                                                    sy6Var2.Q(x7cVar3, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            d8f d8fVar4 = d8fVar3;
                                                                                            String str4 = str3;
                                                                                            sy6 sy6Var3 = sy6Var2;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar3 != null) {
                                                                                    d8fVar3.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    sy6Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    sy6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final byte b42 = 0;
                                            final String str22 = z0;
                                            final d8f d8fVar22 = d8fVar;
                                            final boolean z42 = z;
                                            nm.h3(new Runnable() { // from class: by6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    x7c x7cVar3 = x7cVar2;
                                                    boolean z5 = z42;
                                                    final d8f d8fVar3 = d8fVar22;
                                                    final String str3 = str22;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final sy6 sy6Var2 = sy6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = sy6Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    sy6Var2.Q(x7cVar3, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            d8f d8fVar4 = d8fVar3;
                                                                            String str4 = str3;
                                                                            sy6 sy6Var3 = sy6Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar3 != null) {
                                                                    d8fVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    sy6Var2.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    sy6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = sy6Var2.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5) {
                                                                    sy6Var2.Q(x7cVar3, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            d8f d8fVar4 = d8fVar3;
                                                                            String str4 = str3;
                                                                            sy6 sy6Var3 = sy6Var2;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar3 != null) {
                                                                    d8fVar3.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    sy6Var2.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    sy6Var2.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final sy6 sy6Var2 = this.b;
                                            final x7c x7cVar3 = x7cVar;
                                            try {
                                                sQLiteCursor2 = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", x7cVar3.short_name.toLowerCase());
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
                                                                tg4.g(th, true);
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
                                                            final byte b5 = 1;
                                                            final String str3 = z0;
                                                            final d8f d8fVar3 = d8fVar;
                                                            final boolean z5 = z;
                                                            nm.h3(new Runnable() { // from class: by6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    x7c x7cVar32 = x7cVar3;
                                                                    boolean z52 = z5;
                                                                    final d8f d8fVar32 = d8fVar3;
                                                                    final String str32 = str3;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final sy6 sy6Var22 = sy6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            d8f d8fVar4 = d8fVar32;
                                                                                            String str4 = str32;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar32 != null) {
                                                                                    d8fVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z52) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            d8f d8fVar4 = d8fVar32;
                                                                                            String str4 = str32;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar32 != null) {
                                                                                    d8fVar32.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final byte b52 = 1;
                                            final String str32 = z0;
                                            final d8f d8fVar32 = d8fVar;
                                            final boolean z52 = z;
                                            nm.h3(new Runnable() { // from class: by6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    x7c x7cVar32 = x7cVar3;
                                                    boolean z522 = z52;
                                                    final d8f d8fVar322 = d8fVar32;
                                                    final String str322 = str32;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final sy6 sy6Var22 = sy6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            d8f d8fVar4 = d8fVar322;
                                                                            String str4 = str322;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar322 != null) {
                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            d8f d8fVar4 = d8fVar322;
                                                                            String str4 = str322;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar322 != null) {
                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                        if (x7cVar instanceof h8c) {
                            final byte b3 = 1;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: wx6
                                public final /* synthetic */ sy6 b;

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
                                            final sy6 sy6Var = this.b;
                                            final x7c x7cVar2 = x7cVar;
                                            try {
                                                sQLiteCursor = sy6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(x7cVar2.id));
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
                                                            tg4.g(th, true);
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
                                                            final byte b42 = 0;
                                                            final String str22 = z0;
                                                            final d8f d8fVar22 = d8fVar;
                                                            final boolean z42 = z;
                                                            nm.h3(new Runnable() { // from class: by6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    x7c x7cVar32 = x7cVar2;
                                                                    boolean z522 = z42;
                                                                    final d8f d8fVar322 = d8fVar22;
                                                                    final String str322 = str22;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                                    final sy6 sy6Var22 = sy6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            d8f d8fVar4 = d8fVar322;
                                                                                            String str4 = str322;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar322 != null) {
                                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            d8f d8fVar4 = d8fVar322;
                                                                                            String str4 = str322;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar322 != null) {
                                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final byte b422 = 0;
                                            final String str222 = z0;
                                            final d8f d8fVar222 = d8fVar;
                                            final boolean z422 = z;
                                            nm.h3(new Runnable() { // from class: by6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    x7c x7cVar32 = x7cVar2;
                                                    boolean z522 = z422;
                                                    final d8f d8fVar322 = d8fVar222;
                                                    final String str322 = str222;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet3;
                                                    final sy6 sy6Var22 = sy6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            d8f d8fVar4 = d8fVar322;
                                                                            String str4 = str322;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar322 != null) {
                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z522) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            d8f d8fVar4 = d8fVar322;
                                                                            String str4 = str322;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar322 != null) {
                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final sy6 sy6Var2 = this.b;
                                            final x7c x7cVar3 = x7cVar;
                                            try {
                                                sQLiteCursor2 = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", x7cVar3.short_name.toLowerCase());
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
                                                                tg4.g(th, true);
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
                                                            final byte b52 = 1;
                                                            final String str32 = z0;
                                                            final d8f d8fVar32 = d8fVar;
                                                            final boolean z52 = z;
                                                            nm.h3(new Runnable() { // from class: by6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    x7c x7cVar32 = x7cVar3;
                                                                    boolean z522 = z52;
                                                                    final d8f d8fVar322 = d8fVar32;
                                                                    final String str322 = str32;
                                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                                    final sy6 sy6Var22 = sy6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b6;
                                                                                            d8f d8fVar4 = d8fVar322;
                                                                                            String str4 = str322;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar322 != null) {
                                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                                if (stickerSet != null) {
                                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = sy6Var22.M0;
                                                                            if (tL_messages_stickerSet6 == null) {
                                                                                if (!z522) {
                                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                                        @Override // w7f
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            TLRPC.StickerSet stickerSet2;
                                                                                            TLRPC.StickerSet stickerSet22;
                                                                                            byte b8 = b7;
                                                                                            d8f d8fVar4 = d8fVar322;
                                                                                            String str4 = str322;
                                                                                            sy6 sy6Var3 = sy6Var22;
                                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    sy6Var3.M0.remove(str4);
                                                                                                    if (d8fVar4 != null) {
                                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                                    }
                                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                                if (d8fVar322 != null) {
                                                                                    d8fVar322.a(tL_messages_stickerSet6);
                                                                                }
                                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                                if (stickerSet2 != null) {
                                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                                }
                                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                                            final byte b522 = 1;
                                            final String str322 = z0;
                                            final d8f d8fVar322 = d8fVar;
                                            final boolean z522 = z;
                                            nm.h3(new Runnable() { // from class: by6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    x7c x7cVar32 = x7cVar3;
                                                    boolean z5222 = z522;
                                                    final d8f d8fVar3222 = d8fVar322;
                                                    final String str3222 = str322;
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = tL_messages_stickerSet5;
                                                    final sy6 sy6Var22 = sy6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b6;
                                                                            d8f d8fVar4 = d8fVar3222;
                                                                            String str4 = str3222;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar3222 != null) {
                                                                    d8fVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet = tL_messages_stickerSet6.set;
                                                                if (stickerSet != null) {
                                                                    sy6Var22.M.k(stickerSet.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = sy6Var22.M0;
                                                            if (tL_messages_stickerSet6 == null) {
                                                                if (!z5222) {
                                                                    sy6Var22.Q(x7cVar32, new w7f() { // from class: sv6
                                                                        @Override // w7f
                                                                        public final void a(Object obj, Object obj2) {
                                                                            TLRPC.StickerSet stickerSet2;
                                                                            TLRPC.StickerSet stickerSet22;
                                                                            byte b8 = b7;
                                                                            d8f d8fVar4 = d8fVar3222;
                                                                            String str4 = str3222;
                                                                            sy6 sy6Var3 = sy6Var22;
                                                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet7 = (TLRPC.TL_messages_stickerSet) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet2 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet2.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    sy6Var3.M0.remove(str4);
                                                                                    if (d8fVar4 != null) {
                                                                                        d8fVar4.a(tL_messages_stickerSet7);
                                                                                    }
                                                                                    if (tL_messages_stickerSet7 != null && (stickerSet22 = tL_messages_stickerSet7.set) != null) {
                                                                                        sy6Var3.M.k(stickerSet22.id, tL_messages_stickerSet7);
                                                                                        sy6Var3.R.put(tL_messages_stickerSet7.set.short_name.toLowerCase(), tL_messages_stickerSet7);
                                                                                        sy6Var3.Z1(tL_messages_stickerSet7);
                                                                                        sy6Var3.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet7.set.id), tL_messages_stickerSet7);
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
                                                                if (d8fVar3222 != null) {
                                                                    d8fVar3222.a(tL_messages_stickerSet6);
                                                                }
                                                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet6.set;
                                                                if (stickerSet2 != null) {
                                                                    sy6Var22.M.k(stickerSet2.id, tL_messages_stickerSet6);
                                                                    sy6Var22.R.put(tL_messages_stickerSet6.set.short_name.toLowerCase(), tL_messages_stickerSet6);
                                                                }
                                                                sy6Var22.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet6.set.id), tL_messages_stickerSet6);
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
                        Q(x7cVar, new ew0((Object) this, z0, (Object) d8fVar, (Object) x7cVar, (byte) 12));
                        return null;
                    }
                }
            }
            if ((x7cVar instanceof h8c) && (str = x7cVar.short_name) != null) {
                String lowerCase = str.toLowerCase();
                ConcurrentHashMap concurrentHashMap = this.R;
                if (concurrentHashMap.containsKey(lowerCase)) {
                    tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) concurrentHashMap.get(x7cVar.short_name.toLowerCase());
                    if (tL_messages_stickerSet != null) {
                    }
                }
            }
            if ((!(x7cVar instanceof b8c) || (tL_messages_stickerSet = this.S) == null) && (!(x7cVar instanceof a8c) || (tL_messages_stickerSet = this.T) == null)) {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null) {
            }
        }
        return null;
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !crh.e(8200) || this.currentAccount != b6f.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            dqb dqbVar = (dqb) arrayList2.get(i);
            o1(yt5.b(dqbVar.activate_animation), 0);
            o1(yt5.b(dqbVar.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            o1(yt5.b(((dqb) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void n2(long j, dtc dtcVar) {
        oqb oqbVar = (oqb) this.B1.get(dtcVar.bot_id + "_" + j);
        if (oqbVar != null) {
            oqbVar.commands = dtcVar.commands;
            getNotificationCenter().k(yv7.F0, oqbVar, 0);
        }
        getMessagesStorage().a.b(new ti6((Object) this, (Object) dtcVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, xo6 xo6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        xo6 xo6Var2 = new xo6();
        for (int i = 0; i < arrayList2.size(); i++) {
            qzc qzcVar = (qzc) arrayList2.get(i);
            xo6Var2.k(qzcVar.id, qzcVar);
        }
        xo6 xo6Var3 = new xo6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            tub tubVar = (tub) arrayList3.get(i3);
            xo6Var3.k(tubVar.id, tubVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new xa7(this.currentAccount, (TLRPC.Message) arrayList.get(i4), xo6Var2, xo6Var3, false, false));
        }
        nm.h3(new ku0(this, arrayList2, z, arrayList3, arrayList4, xo6Var, j));
    }

    public final TLRPC.TL_messages_stickerSet o0(x7c x7cVar, boolean z) {
        return n0(x7cVar, null, z, false, null);
    }

    public final void o1(yt5 yt5Var, int i) {
        getFileLoader().Y(yt5Var, null, null, i, 11);
    }

    public final void o2() {
        xa7 xa7Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            xa7 xa7Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            xa7 xa7Var3 = (xa7) arrayList3.get(i);
            if ((!xa7Var3.K2() || xa7Var3.V2) && !hashSet.contains(Integer.valueOf(xa7Var3.j1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((xa7) arrayList2.get(i3)).j1() == xa7Var3.j1()) {
                        xa7Var2 = (xa7) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (xa7Var2 != null) {
                    xa7Var3.O(xa7Var2);
                    xa7Var3.z0 = xa7Var2.z0;
                    xa7Var3.y0 = xa7Var2.y0;
                }
                xa7Var3.p2 = true;
                arrayList.add(xa7Var3);
                hashSet.add(Integer.valueOf(xa7Var3.j1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            xa7 xa7Var4 = (xa7) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(xa7Var4.j1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        xa7Var = null;
                        break;
                    } else {
                        if (((xa7) arrayList2.get(i5)).j1() == xa7Var4.j1()) {
                            xa7Var = (xa7) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (xa7Var != null) {
                    xa7Var4.O(xa7Var);
                    xa7Var4.z0 = xa7Var.z0;
                    xa7Var4.y0 = xa7Var.y0;
                }
                xa7Var4.p2 = true;
                arrayList.add(xa7Var4);
                hashSet.add(Integer.valueOf(xa7Var4.j1()));
            }
        }
    }

    public final void p() {
        int h = asa.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (fna.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((tsc) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new dy6((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 1));
    }

    public final TLRPC.TL_messages_stickerSet p0(String str) {
        return (TLRPC.TL_messages_stickerSet) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new vu9(str, this.currentAccount));
        uu9 uu9Var = this.D0;
        uu9Var.getClass();
        tu9 tu9Var = new tu9();
        tu9Var.b = str;
        int i = uu9Var.d;
        uu9Var.d = i + 1;
        tu9Var.c = i;
        tu9Var.d = true;
        uu9Var.e.add(tu9Var);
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
        getFileLoader().Y(yt5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(TLRPC.Message message) {
        r2(message, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.StickerSet stickerSet = ((rrc) arrayList.get(i)).set;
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
            i0e i0eVar = new i0e();
            i0eVar.emoticon = nz3.c("⭐").concat(nz3.c("⭐"));
            i0eVar.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(i0eVar, new pv6(this, b));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (xa7.j4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.b0(yt5.b(document), null, null, "webp", null, 1);
                xt5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.Z(yt5.d(xa7.K1(document), document), null, null, null, "tgs", null, 1);
                xt5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void r2(TLRPC.Message message, boolean z) {
        if (message != null) {
            TLRPC.Document J0 = xa7.J0(message);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = J0.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        x7c x7cVar = documentAttribute.stickerset;
                        if (!(x7cVar instanceof e8c)) {
                            str = x7cVar.short_name;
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
                    nm.h3(new in6((Object) this, (Object) message, (Object) str, (byte) 9));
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

    public final void s1(rrc rrcVar) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        if (rrcVar == null || (stickerSet = rrcVar.set) == null || (y = og4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
            return;
        }
        TLRPC.Document document = rrcVar.cover;
        if (document == null) {
            if (rrcVar.covers.isEmpty()) {
                return;
            } else {
                document = rrcVar.covers.get(0);
            }
        }
        yt5 k = yt5.k(y, document, rrcVar.set.thumb_version);
        if (k != null) {
            getFileLoader().Y(k, rrcVar, k.p == 1 ? "tgs" : "webp", 3, 1);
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
        h0e h0eVar = new h0e();
        h0eVar.stickerset = xa7.o1(message);
        getConnectionsManager().sendRequest(h0eVar, new kw6(this, str, (byte) 0));
    }

    public final String t0(long j) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.M.f(j);
        if (tL_messages_stickerSet != null) {
            return tL_messages_stickerSet.set.short_name;
        }
        xo6[] xo6VarArr = this.x0;
        rrc rrcVar = (rrc) xo6VarArr[0].f(j);
        if (rrcVar != null) {
            return rrcVar.set.short_name;
        }
        rrc rrcVar2 = (rrc) xo6VarArr[1].f(j);
        if (rrcVar2 != null) {
            return rrcVar2.set.short_name;
        }
        return null;
    }

    public final void t1(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        yt5 k;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || (y = og4.y(stickerSet.thumbs, 90, false, null, false)) == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty() || (k = yt5.k(y, arrayList.get(0), tL_messages_stickerSet.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().Y(k, tL_messages_stickerSet, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void u1(int i, z9d z9dVar, Runnable runnable) {
        final xo6 xo6Var;
        final z9d z9dVar2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (z9dVar.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), z9dVar.hash2, runnable);
            return;
        }
        sy6 sy6Var = this;
        int i4 = i;
        xo6 xo6Var2 = new xo6();
        int i5 = 0;
        while (i5 < z9dVar.sets.size()) {
            final TLRPC.StickerSet stickerSet = z9dVar.sets.get(i5);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) sy6Var.M.f(stickerSet.id);
            if (tL_messages_stickerSet != null) {
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                if (stickerSet2.hash == stickerSet.hash) {
                    stickerSet2.archived = stickerSet.archived;
                    stickerSet2.installed = stickerSet.installed;
                    stickerSet2.official = stickerSet.official;
                    xo6Var2.k(stickerSet2.id, tL_messages_stickerSet);
                    arrayList.add(tL_messages_stickerSet);
                    if (xo6Var2.m() == z9dVar.sets.size()) {
                        sy6Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), z9dVar.hash2, null);
                    }
                    xo6Var = xo6Var2;
                    z9dVar2 = z9dVar;
                    i3 = i5;
                    i5 = i3 + 1;
                    xo6Var2 = xo6Var;
                    z9dVar = z9dVar2;
                }
            }
            arrayList.add(null);
            h0e h0eVar = new h0e();
            f8c f8cVar = new f8c();
            h0eVar.stickerset = f8cVar;
            f8cVar.id = stickerSet.id;
            f8cVar.access_hash = stickerSet.access_hash;
            ConnectionsManager connectionsManager = sy6Var.getConnectionsManager();
            final int i6 = i4;
            final sy6 sy6Var2 = sy6Var;
            xo6Var = xo6Var2;
            z9dVar2 = z9dVar;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: yx6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    nm.h3(new no3(sy6.this, tLObject, arrayList, i3, xo6Var, stickerSet, z9dVar2, i6));
                }
            };
            sy6Var = sy6Var2;
            i4 = i6;
            connectionsManager.sendRequest(h0eVar, requestDelegate);
            i5 = i3 + 1;
            xo6Var2 = xo6Var;
            z9dVar = z9dVar2;
        }
        runnable.run();
    }

    public final boolean v() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void v1(String str, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z2, int i) {
        nm.h3(new jw6(this, str, (byte) 5));
        Utilities.d.b(new sx6(this, z2, tL_messages_stickerSet, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        nm.h3(new tv6(this, z, (byte) 1));
        Utilities.d.b(new Runnable() { // from class: rx6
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
                sy6 sy6Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                sy6 sy6Var2 = sy6.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    sy6Var = sy6Var2;
                    nm.i3(new b81(sy6Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    sy6Var = sy6Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    sy6 sy6Var3 = sy6Var;
                    nm.h3(new iw6(sy6Var3, z4, i4, objArr == true ? 1 : 0));
                    sy6Var3.L1(z4, null, null, i4, 0L, z9);
                    return;
                }
                sy6 sy6Var4 = sy6Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final xo6 xo6Var = new xo6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        rrc rrcVar = (rrc) arrayList3.get(i5);
                        arrayList4.add(rrcVar);
                        xo6Var.k(rrcVar.set.id, rrcVar);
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
                        sy6Var4.L1(z5, arrayList4, arrayList5, i3, j4, z6);
                        sy6Var4 = sy6Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final sy6 sy6Var5 = sy6Var4;
                    nm.h3(new Runnable() { // from class: hw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sy6 sy6Var6 = sy6.this;
                            ArrayList[] arrayListArr = sy6Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            sy6Var6.x0[z12 ? 1 : 0] = xo6Var;
                            sy6Var6.w0[z12 ? 1 : 0] = arrayList4;
                            sy6Var6.t0[z12 ? 1 : 0] = j6;
                            sy6Var6.u0[z12 ? 1 : 0] = i6;
                            sy6Var6.v0 = z10;
                            sy6Var6.d1(z12 ? 6 : 3, true, false);
                            sy6Var6.getNotificationCenter().k(z12 ? yv7.C0 : yv7.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    tg4.g(th, true);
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
            h0e h0eVar = new h0e();
            h0eVar.stickerset = new d8c();
            getConnectionsManager().sendRequest(h0eVar, new pv6(this, b));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        tsc tscVar;
        if (getUserConfig().Z) {
            b6f userConfig = getUserConfig();
            int i = z ? userConfig.J : userConfig.I;
            int max = i != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i) : 60;
            ArrayList arrayList = z ? this.o1 : this.n1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    tscVar = null;
                    break;
                }
                tscVar = (tsc) arrayList.get(i3);
                if (tscVar.peer.user_id == j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (tscVar == null) {
                tscVar = new tsc();
                tic ticVar = new tic();
                tscVar.peer = ticVar;
                ticVar.user_id = j;
                arrayList.add(tscVar);
            }
            tscVar.rating = Math.exp(max / getMessagesController().X2) + tscVar.rating;
            Collections.sort(arrayList, new uf6((byte) 7));
            if (arrayList.size() > 20) {
                rh4.v(1, arrayList);
            }
            getMessagesStorage().a.b(new jx6(this, j, z ? 3 : 1, tscVar.rating));
            getNotificationCenter().k(z ? yv7.W0 : yv7.V0, new Object[0]);
        }
    }

    public final void x1(final pcd pcdVar, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<TLRPC.Message> arrayList;
        if (y21.a) {
            ArrayList<TLRPC.Message> arrayList2 = pcdVar.messages;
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
            du2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            du2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            du2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            tg4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = pcdVar.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (pcdVar.messages.size() <= 1 && i4 != 0)) && !fj3.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                xt5.T(pcdVar.messages);
                getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                getMessagesStorage().a.b(new ex6(this, i4, pcdVar.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: gy6
                @Override // java.lang.Runnable
                public final void run() {
                    pcd pcdVar2;
                    sy6 sy6Var;
                    xo6 xo6Var = new xo6();
                    int i13 = 0;
                    while (true) {
                        pcdVar2 = pcdVar;
                        if (i13 >= pcdVar2.users.size()) {
                            break;
                        }
                        qzc qzcVar = pcdVar2.users.get(i13);
                        xo6Var.k(qzcVar.id, qzcVar);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = pcdVar2.messages.size();
                        sy6Var = sy6.this;
                        if (i14 >= size2) {
                            break;
                        }
                        xa7 xa7Var = new xa7(sy6Var.currentAccount, pcdVar2.messages.get(i14), xo6Var, (xo6) null, true, false);
                        xa7Var.R();
                        arrayList3.add(xa7Var);
                        i14++;
                    }
                    sy6Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    bx6 bx6Var = new bx6(sy6Var, pcdVar2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (sy6Var.getMessagesController().o4.w(j5)) {
                        sy6Var.getMessagesStorage().a.b(new in6(sy6Var, arrayList3, bx6Var, (byte) 10));
                    } else {
                        bx6Var.run();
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
        h0e h0eVar = new h0e();
        h0eVar.stickerset = new c8c();
        getConnectionsManager().sendRequest(h0eVar, new pv6(this, (byte) 6));
    }

    public final void y0(long j) {
        qzc b22;
        if (!getUserConfig().Z || !fj3.D(j) || (b22 = getMessagesController().b2(Long.valueOf(j))) == null || b22.bot || b22.self) {
            return;
        }
        getMessagesStorage().a.b(new rw6(this, j, (byte) 2));
    }

    public final void y1(wpb wpbVar, long j, int i, boolean z) {
        boolean z2;
        if (wpbVar != null && i != 0) {
            this.b = wpbVar;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        byte b = 0;
        if (wpbVar != null) {
            if (!z) {
                getMessagesStorage().r1(wpbVar.users, null, true, true);
            }
            getMessagesController().q4(wpbVar.users, z);
            nm.h3(new fy6(this, b));
            z2 = false;
            for (int i3 = 0; i3 < wpbVar.bots.size(); i3++) {
                if (wpbVar.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    wpbVar.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new xd7((Object) this, (Object) wpbVar, j, i, (byte) 8));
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
            getMessagesController().q4(tL_help_premiumPromo.users, z);
            nm.h3(new fy6(this, (byte) 3));
        }
        if (!z) {
            if (tL_help_premiumPromo != null) {
                getMessagesStorage().a.b(new lb5((Object) this, (Object) tL_help_premiumPromo, i, (byte) 9));
            }
            this.I = false;
        } else if (tL_help_premiumPromo == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            V0(false);
        } else {
            this.I = false;
        }
    }
}
