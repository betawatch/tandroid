package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class MediaInfo extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final JSONObject L;
    public final String a;
    public final int b;
    public final String c;
    public final uz6 d;
    public final long e;
    public final ArrayList f;
    public final uhe h;
    public String n;
    public ArrayList r;
    public ArrayList s;
    public final String w;
    public final r8f x;
    public final long y;

    static {
        Pattern pattern = gf1.a;
        CREATOR = new sbg((byte) 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaInfo(JSONObject jSONObject) {
        this(jSONObject.optString("contentId"), -1, null, null, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null);
        char c;
        double d;
        int i;
        int i2;
        m7h m7hVar;
        String optString = jSONObject.optString("streamType", "NONE");
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        if ("NONE".equals(optString)) {
            this.b = 0;
            c = 0;
        } else if ("BUFFERED".equals(optString)) {
            this.b = 1;
            c = 1;
        } else if ("LIVE".equals(optString)) {
            this.b = 2;
            c = 2;
        } else {
            this.b = -1;
            c = 65535;
        }
        this.c = gf1.a("contentType", jSONObject);
        if (jSONObject.has("metadata")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            uz6 uz6Var = new uz6(jSONObject2.getInt("metadataType"));
            this.d = uz6Var;
            uz6Var.f(jSONObject2);
        }
        this.e = -1L;
        if (c != 2 && jSONObject.has("duration") && !jSONObject.isNull("duration")) {
            double optDouble = jSONObject.optDouble("duration", 0.0d);
            if (!Double.isNaN(optDouble) && !Double.isInfinite(optDouble) && optDouble >= 0.0d) {
                this.e = (long) (optDouble * 1000.0d);
            }
        }
        int i6 = 4;
        if (jSONObject.has("tracks")) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("tracks");
            int i7 = 0;
            d = 0.0d;
            while (i7 < jSONArray.length()) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i7);
                long j = jSONObject3.getLong("trackId");
                String optString2 = jSONObject3.optString(TeXSymbolParser.TYPE_ATTR);
                int i8 = "TEXT".equals(optString2) ? i4 : "AUDIO".equals(optString2) ? i3 : "VIDEO".equals(optString2) ? 3 : i5;
                String a = gf1.a("trackContentId", jSONObject3);
                String a2 = gf1.a("trackContentType", jSONObject3);
                String a3 = gf1.a("name", jSONObject3);
                String a4 = gf1.a("language", jSONObject3);
                if (jSONObject3.has("subtype")) {
                    String string = jSONObject3.getString("subtype");
                    i2 = "SUBTITLES".equals(string) ? i4 : "CAPTIONS".equals(string) ? i3 : "DESCRIPTIONS".equals(string) ? 3 : "CHAPTERS".equals(string) ? i6 : "METADATA".equals(string) ? 5 : -1;
                } else {
                    i2 = i5;
                }
                if (jSONObject3.has("roles")) {
                    Object[] objArr = new Object[i6];
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("roles");
                    int i9 = i5;
                    int i10 = i9;
                    while (i9 < jSONArray2.length()) {
                        String optString3 = jSONArray2.optString(i9);
                        optString3.getClass();
                        int i11 = i10 + 1;
                        int length = objArr.length;
                        if (length < i11) {
                            objArr = Arrays.copyOf(objArr, o6i.a(length, i11));
                        }
                        objArr[i10] = optString3;
                        i9++;
                        i10 = i11;
                    }
                    m7hVar = y5h.z(i10, objArr);
                } else {
                    m7hVar = null;
                }
                arrayList.add(new MediaTrack(j, i8, a, a2, a3, a4, i2, m7hVar, jSONObject3.optJSONObject("customData")));
                i7++;
                i6 = 4;
                i3 = 2;
                i4 = 1;
                i5 = 0;
            }
            this.f = new ArrayList(arrayList);
        } else {
            d = 0.0d;
            this.f = null;
        }
        if (jSONObject.has("textTrackStyle")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("textTrackStyle");
            uhe uheVar = new uhe(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
            uheVar.a = (float) jSONObject4.optDouble("fontScale", 1.0d);
            uheVar.b = uhe.d(jSONObject4.optString("foregroundColor"));
            uheVar.c = uhe.d(jSONObject4.optString("backgroundColor"));
            if (jSONObject4.has("edgeType")) {
                String string2 = jSONObject4.getString("edgeType");
                if ("NONE".equals(string2)) {
                    uheVar.d = 0;
                } else if ("OUTLINE".equals(string2)) {
                    uheVar.d = 1;
                } else if ("DROP_SHADOW".equals(string2)) {
                    uheVar.d = 2;
                } else if ("RAISED".equals(string2)) {
                    uheVar.d = 3;
                } else if ("DEPRESSED".equals(string2)) {
                    uheVar.d = 4;
                }
            }
            uheVar.e = uhe.d(jSONObject4.optString("edgeColor"));
            if (jSONObject4.has("windowType")) {
                String string3 = jSONObject4.getString("windowType");
                if ("NONE".equals(string3)) {
                    uheVar.f = 0;
                } else if ("NORMAL".equals(string3)) {
                    uheVar.f = 1;
                } else if ("ROUNDED_CORNERS".equals(string3)) {
                    i = 2;
                    uheVar.f = 2;
                    uheVar.h = uhe.d(jSONObject4.optString("windowColor"));
                    if (uheVar.f == i) {
                        uheVar.n = jSONObject4.optInt("windowRoundedCornerRadius", 0);
                    }
                    uheVar.r = gf1.a("fontFamily", jSONObject4);
                    if (jSONObject4.has("fontGenericFamily")) {
                        String string4 = jSONObject4.getString("fontGenericFamily");
                        if ("SANS_SERIF".equals(string4)) {
                            uheVar.s = 0;
                        } else if ("MONOSPACED_SANS_SERIF".equals(string4)) {
                            uheVar.s = 1;
                        } else if ("SERIF".equals(string4)) {
                            uheVar.s = 2;
                        } else if ("MONOSPACED_SERIF".equals(string4)) {
                            uheVar.s = 3;
                        } else if ("CASUAL".equals(string4)) {
                            uheVar.s = 4;
                        } else if ("CURSIVE".equals(string4)) {
                            uheVar.s = 5;
                        } else if ("SMALL_CAPITALS".equals(string4)) {
                            uheVar.s = 6;
                        }
                    }
                    if (jSONObject4.has("fontStyle")) {
                        String string5 = jSONObject4.getString("fontStyle");
                        if ("NORMAL".equals(string5)) {
                            uheVar.w = 0;
                        } else if ("BOLD".equals(string5)) {
                            uheVar.w = 1;
                        } else if ("ITALIC".equals(string5)) {
                            uheVar.w = 2;
                        } else if ("BOLD_ITALIC".equals(string5)) {
                            uheVar.w = 3;
                        }
                    }
                    uheVar.y = jSONObject4.optJSONObject("customData");
                    this.h = uheVar;
                }
            }
            i = 2;
            uheVar.h = uhe.d(jSONObject4.optString("windowColor"));
            if (uheVar.f == i) {
            }
            uheVar.r = gf1.a("fontFamily", jSONObject4);
            if (jSONObject4.has("fontGenericFamily")) {
            }
            if (jSONObject4.has("fontStyle")) {
            }
            uheVar.y = jSONObject4.optJSONObject("customData");
            this.h = uheVar;
        } else {
            this.h = null;
        }
        d(jSONObject);
        this.L = jSONObject.optJSONObject("customData");
        this.w = gf1.a("entity", jSONObject);
        this.H = gf1.a("atvEntity", jSONObject);
        JSONObject optJSONObject = jSONObject.optJSONObject("vmapAdsRequest");
        this.x = optJSONObject != null ? new r8f(gf1.a("adTagUrl", optJSONObject), gf1.a("adsResponse", optJSONObject)) : null;
        if (jSONObject.has("startAbsoluteTime") && !jSONObject.isNull("startAbsoluteTime")) {
            double optDouble2 = jSONObject.optDouble("startAbsoluteTime");
            if (!Double.isNaN(optDouble2) && !Double.isInfinite(optDouble2) && optDouble2 >= d) {
                this.y = (long) (optDouble2 * 1000.0d);
            }
        }
        if (jSONObject.has("contentUrl")) {
            this.I = jSONObject.optString("contentUrl");
        }
        this.J = gf1.a("hlsSegmentFormat", jSONObject);
        this.K = gf1.a("hlsVideoSegmentFormat", jSONObject);
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentId", this.a);
            jSONObject.putOpt("contentUrl", this.I);
            int i = this.b;
            jSONObject.put("streamType", i != 1 ? i != 2 ? "NONE" : "LIVE" : "BUFFERED");
            String str = this.c;
            if (str != null) {
                jSONObject.put("contentType", str);
            }
            uz6 uz6Var = this.d;
            if (uz6Var != null) {
                jSONObject.put("metadata", uz6Var.e());
            }
            long j = this.e;
            if (j <= -1) {
                jSONObject.put("duration", JSONObject.NULL);
            } else {
                Pattern pattern = gf1.a;
                jSONObject.put("duration", j / 1000.0d);
            }
            int i2 = 0;
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                JSONArray jSONArray = new JSONArray();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    jSONArray.put(((MediaTrack) obj).b());
                }
                jSONObject.put("tracks", jSONArray);
            }
            uhe uheVar = this.h;
            if (uheVar != null) {
                jSONObject.put("textTrackStyle", uheVar.b());
            }
            JSONObject jSONObject2 = this.L;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str2 = this.w;
            if (str2 != null) {
                jSONObject.put("entity", str2);
            }
            if (this.r != null) {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList2 = this.r;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    jSONArray2.put(((ba) obj2).b());
                }
                jSONObject.put("breaks", jSONArray2);
            }
            if (this.s != null) {
                JSONArray jSONArray3 = new JSONArray();
                ArrayList arrayList3 = this.s;
                int size3 = arrayList3.size();
                while (i2 < size3) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    jSONArray3.put(((aa) obj3).b());
                }
                jSONObject.put("breakClips", jSONArray3);
            }
            r8f r8fVar = this.x;
            if (r8fVar != null) {
                jSONObject.put("vmapAdsRequest", r8fVar.b());
            }
            long j2 = this.y;
            if (j2 != -1) {
                Pattern pattern2 = gf1.a;
                jSONObject.put("startAbsoluteTime", j2 / 1000.0d);
            }
            jSONObject.putOpt("atvEntity", this.H);
            String str3 = this.J;
            if (str3 != null) {
                jSONObject.put("hlsSegmentFormat", str3);
            }
            String str4 = this.K;
            if (str4 != null) {
                jSONObject.put("hlsVideoSegmentFormat", str4);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b5 A[LOOP:0: B:4:0x0024->B:25:0x00b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01aa A[LOOP:2: B:32:0x00e3->B:57:0x01aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(JSONObject jSONObject) {
        long j;
        aa aaVar;
        ba baVar;
        long j2 = 1000;
        int i = 0;
        if (jSONObject.has("breaks")) {
            JSONArray jSONArray = jSONObject.getJSONArray("breaks");
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    j = j2;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (jSONObject2 != null && jSONObject2.has("id") && jSONObject2.has("position")) {
                    try {
                        String string = jSONObject2.getString("id");
                        long j3 = jSONObject2.getLong("position");
                        Pattern pattern = gf1.a;
                        long j4 = j3 * j2;
                        boolean optBoolean = jSONObject2.optBoolean("isWatched");
                        long optLong = jSONObject2.optLong("duration") * j2;
                        JSONArray optJSONArray = jSONObject2.optJSONArray("breakClipIds");
                        String[] strArr = new String[0];
                        if (optJSONArray != null) {
                            strArr = new String[optJSONArray.length()];
                            j = j2;
                            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                                try {
                                    strArr[i3] = optJSONArray.getString(i3);
                                } catch (JSONException e) {
                                    e = e;
                                    String message = e.getMessage();
                                    Locale locale = Locale.ROOT;
                                    Log.d("AdBreakInfo", "Error while creating an AdBreakInfo from JSON: " + message);
                                    baVar = null;
                                    if (baVar == null) {
                                    }
                                }
                            }
                        } else {
                            j = j2;
                        }
                        baVar = new ba(j4, string, optLong, optBoolean, strArr, jSONObject2.optBoolean("isEmbedded"), jSONObject2.optBoolean("expanded"));
                    } catch (JSONException e2) {
                        e = e2;
                        j = j2;
                    }
                    if (baVar == null) {
                        arrayList.clear();
                        break;
                    } else {
                        arrayList.add(baVar);
                        i2++;
                        j2 = j;
                    }
                } else {
                    j = j2;
                }
                baVar = null;
                if (baVar == null) {
                }
            }
            this.r = new ArrayList(arrayList);
        } else {
            j = 1000;
        }
        if (jSONObject.has("breakClips")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("breakClips");
            ArrayList arrayList2 = new ArrayList(jSONArray2.length());
            while (true) {
                if (i >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                if (jSONObject3 != null && jSONObject3.has("id")) {
                    try {
                        String string2 = jSONObject3.getString("id");
                        long optLong2 = jSONObject3.optLong("duration") * j;
                        String a = gf1.a("clickThroughUrl", jSONObject3);
                        String a2 = gf1.a("contentUrl", jSONObject3);
                        String a3 = gf1.a("mimeType", jSONObject3);
                        if (a3 == null) {
                            a3 = gf1.a("contentType", jSONObject3);
                        }
                        String str = a3;
                        String a4 = gf1.a("title", jSONObject3);
                        JSONObject optJSONObject = jSONObject3.optJSONObject("customData");
                        String a5 = gf1.a("contentId", jSONObject3);
                        String a6 = gf1.a("posterUrl", jSONObject3);
                        long intValue = jSONObject3.has("whenSkippable") ? ((Integer) jSONObject3.get("whenSkippable")).intValue() * j : -1L;
                        String a7 = gf1.a("hlsSegmentFormat", jSONObject3);
                        JSONObject optJSONObject2 = jSONObject3.optJSONObject("vastAdsRequest");
                        aaVar = new aa(string2, a4, optLong2, a2, str, a, (optJSONObject == null || optJSONObject.length() == 0) ? null : optJSONObject.toString(), a5, a6, intValue, a7, optJSONObject2 == null ? null : new r8f(gf1.a("adTagUrl", optJSONObject2), gf1.a("adsResponse", optJSONObject2)));
                    } catch (JSONException e3) {
                        String message2 = e3.getMessage();
                        Locale locale2 = Locale.ROOT;
                        Log.d("AdBreakClipInfo", "Error while creating an AdBreakClipInfo from JSON: " + message2);
                    }
                    if (aaVar != null) {
                        arrayList2.clear();
                        break;
                    } else {
                        arrayList2.add(aaVar);
                        i++;
                    }
                }
                aaVar = null;
                if (aaVar != null) {
                }
            }
            this.s = new ArrayList(arrayList2);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaInfo) {
                MediaInfo mediaInfo = (MediaInfo) obj;
                JSONObject jSONObject = this.L;
                boolean z = jSONObject == null;
                JSONObject jSONObject2 = mediaInfo.L;
                if (z != (jSONObject2 == null) || ((jSONObject != null && jSONObject2 != null && !w36.a(jSONObject, jSONObject2)) || !gf1.d(this.a, mediaInfo.a) || this.b != mediaInfo.b || !gf1.d(this.c, mediaInfo.c) || !gf1.d(this.d, mediaInfo.d) || this.e != mediaInfo.e || !gf1.d(this.f, mediaInfo.f) || !gf1.d(this.h, mediaInfo.h) || !gf1.d(this.r, mediaInfo.r) || !gf1.d(this.s, mediaInfo.s) || !gf1.d(this.w, mediaInfo.w) || !gf1.d(this.x, mediaInfo.x) || this.y != mediaInfo.y || !gf1.d(this.H, mediaInfo.H) || !gf1.d(this.I, mediaInfo.I) || !gf1.d(this.J, mediaInfo.J) || !gf1.d(this.K, mediaInfo.K))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Long.valueOf(this.e), String.valueOf(this.L), this.f, this.h, this.r, this.s, this.w, this.x, Long.valueOf(this.y), this.H, this.J, this.K});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.L;
        this.n = jSONObject == null ? null : jSONObject.toString();
        int r = wwh.r(parcel, 20293);
        String str = this.a;
        if (str == null) {
            str = "";
        }
        wwh.l(parcel, 2, str);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.l(parcel, 4, this.c);
        wwh.k(parcel, 5, this.d, i);
        wwh.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        wwh.p(parcel, 7, this.f);
        wwh.k(parcel, 8, this.h, i);
        wwh.l(parcel, 9, this.n);
        ArrayList arrayList = this.r;
        wwh.p(parcel, 10, arrayList == null ? null : DesugarCollections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.s;
        wwh.p(parcel, 11, arrayList2 != null ? DesugarCollections.unmodifiableList(arrayList2) : null);
        wwh.l(parcel, 12, this.w);
        wwh.k(parcel, 13, this.x, i);
        wwh.q(parcel, 14, 8);
        parcel.writeLong(this.y);
        wwh.l(parcel, 15, this.H);
        wwh.l(parcel, 16, this.I);
        wwh.l(parcel, 17, this.J);
        wwh.l(parcel, 18, this.K);
        wwh.s(parcel, r);
    }

    public MediaInfo(String str, int i, String str2, uz6 uz6Var, long j, ArrayList arrayList, uhe uheVar, String str3, ArrayList arrayList2, ArrayList arrayList3, String str4, r8f r8fVar, long j2, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = uz6Var;
        this.e = j;
        this.f = arrayList;
        this.h = uheVar;
        this.n = str3;
        if (str3 != null) {
            try {
                this.L = new JSONObject(this.n);
            } catch (JSONException unused) {
                this.L = null;
                this.n = null;
            }
        } else {
            this.L = null;
        }
        this.r = arrayList2;
        this.s = arrayList3;
        this.w = str4;
        this.x = r8fVar;
        this.y = j2;
        this.H = str5;
        this.I = str6;
        this.J = str7;
        this.K = str8;
        if (this.a == null && str6 == null && str4 == null) {
            ji6.l("Either contentID or contentUrl or entity should be set");
            throw null;
        }
    }
}
