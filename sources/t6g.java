// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t6g {
    public static final HashMap e = new HashMap();
    public static HashMap f;
    public String a;
    public m7g b;
    public hdd c;
    public final HashMap d = new HashMap();

    public static void a(qrc qrcVar) {
        psc pscVar;
        String str;
        if (qrcVar != null) {
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                a(qrcVar2);
                return;
            }
            if (!qrcVar.texts.isEmpty()) {
                a((qrc) b50.g(1, qrcVar.texts));
                return;
            }
            if (!(qrcVar instanceof psc) || (str = (pscVar = (psc) qrcVar).text_plain) == null || str.endsWith(" ")) {
                return;
            }
            pscVar.text_plain += ' ';
        }
    }

    public static void b(qrc qrcVar) {
        if (qrcVar != null) {
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                b(qrcVar2);
                return;
            }
            if (!qrcVar.texts.isEmpty()) {
                b((qrc) b50.g(1, qrcVar.texts));
                return;
            }
            if (qrcVar instanceof psc) {
                StringBuilder sb = new StringBuilder();
                psc pscVar = (psc) qrcVar;
                sb.append(pscVar.text_plain);
                sb.append('\n');
                pscVar.text_plain = sb.toString();
            }
        }
    }

    public static qrc c(qrc qrcVar, JSONObject jSONObject) {
        String optString = jSONObject.optString("id");
        if (TextUtils.isEmpty(optString)) {
            return qrcVar;
        }
        rrc rrcVar = new rrc();
        rrcVar.text = qrcVar;
        rrcVar.name = optString;
        return rrcVar;
    }

    public static qrc d(qrc qrcVar, String str, String str2) {
        wsc wscVar;
        String str3;
        if (qrcVar == null) {
            return qrcVar;
        }
        if (qrcVar instanceof asc) {
            asc ascVar = (asc) qrcVar;
            asc ascVar2 = new asc();
            for (int i = 0; i < ascVar.texts.size(); i++) {
                qrc d = d(ascVar.texts.get(i), str, str2);
                if (d != null) {
                    ascVar2.texts.add(d);
                }
            }
            return ascVar2;
        }
        if (!(qrcVar instanceof wsc) || (str3 = (wscVar = (wsc) qrcVar).url) == null) {
            return qrcVar;
        }
        if (!str3.toLowerCase().equals("#" + str2)) {
            if (!TextUtils.equals(wscVar.url.toLowerCase(), str + "#" + str2)) {
                return qrcVar;
            }
        }
        return null;
    }

    public static tm1 e(ow0 ow0Var, xjf xjfVar) {
        boolean[] zArr = {false};
        t6g t6gVar = new t6g();
        t6gVar.a = ow0Var.getUrl();
        yze yzeVar = !i21.a ? null : new yze("WebInstantView");
        a aVar = new a(yze.d(yzeVar, "getHTML"), zArr, yzeVar, t6gVar, xjfVar);
        System.currentTimeMillis();
        ow0Var.evaluateJavascript(pm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "true"), new m6g(t6gVar, ow0Var, new File(pm.F0(), "archive.mht"), aVar, (byte) 0));
        return new tm1(zArr, (byte) 9);
    }

    public static boolean f(JSONArray jSONArray) {
        List asList = Arrays.asList("b", "strong", "span", "img", "i", "s", "a", "code", "mark", "sub", "sup");
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (!(obj instanceof String)) {
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    String optString = jSONObject.optString("tag");
                    if (!asList.contains(optString)) {
                        if ("div".equalsIgnoreCase(optString) || "span".equalsIgnoreCase(optString)) {
                            f(jSONObject.optJSONArray("content"));
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static void g(s6g s6gVar, ImageReceiver imageReceiver, Runnable runnable) {
        t6g t6gVar;
        lk6 lk6Var;
        Bitmap decodeStream;
        if (s6gVar == null || (t6gVar = s6gVar.a) == null) {
            return;
        }
        HashMap hashMap = t6gVar.d;
        try {
            if (t6gVar.b != null) {
                Iterator it = s6gVar.c.iterator();
                lk6Var = null;
                while (it.hasNext()) {
                    lk6Var = (lk6) ((HashMap) t6gVar.b.d).get((String) it.next());
                    if (lk6Var != null) {
                        break;
                    }
                }
            } else {
                lk6Var = null;
            }
            if (lk6Var == null) {
                if (hashMap.containsKey(s6gVar.b)) {
                    imageReceiver.d0((Bitmap) hashMap.get(s6gVar.b));
                    return;
                }
                HashMap hashMap2 = f;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    f = hashMap2;
                }
                ArrayList arrayList = (ArrayList) hashMap2.get(s6gVar.b);
                if (arrayList == null) {
                    f.put(s6gVar.b, new ArrayList());
                    new bk5(new x1g(t6gVar, s6gVar, (byte) 5)).execute(s6gVar.b);
                    return;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Pair) arrayList.get(i)).first == imageReceiver) {
                        return;
                    }
                }
                arrayList.add(new Pair(imageReceiver, runnable));
                return;
            }
            mk6 mk6Var = (mk6) lk6Var.a.get("content-type");
            boolean contains = (mk6Var == null ? null : mk6Var.a).contains("svg");
            int i2 = s6gVar.d;
            if (!contains) {
                if (i2 <= 0 || s6gVar.e <= 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(lk6Var.a(), null, options);
                    int i3 = s6gVar.d;
                    int i4 = s6gVar.e;
                    if (i3 == 0) {
                        int i5 = options.outWidth;
                        if (i4 == 0) {
                            s6gVar.d = i5;
                            s6gVar.e = options.outHeight;
                        } else {
                            s6gVar.d = (int) ((i5 / options.outHeight) * i4);
                        }
                    } else if (i4 == 0) {
                        s6gVar.e = (int) ((options.outHeight / options.outWidth) * i3);
                    }
                    runnable.run();
                }
                decodeStream = BitmapFactory.decodeStream(lk6Var.a());
            } else if (i2 <= 0 || s6gVar.e <= 0) {
                return;
            } else {
                decodeStream = beb.f(lk6Var.a(), pm.M(s6gVar.d), pm.M(s6gVar.e));
            }
            imageReceiver.d0(decodeStream);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public static psc m(String str) {
        psc pscVar = new psc();
        pscVar.text_plain = str;
        return pscVar;
    }

    public static void o(xcd xcdVar) {
        nic nicVar;
        ArrayList<TLRPC.Photo> arrayList;
        HashMap hashMap = e;
        t6g t6gVar = (t6g) hashMap.remove(xcdVar);
        if (t6gVar != null) {
            hashMap.remove(t6gVar.c);
            HashMap hashMap2 = t6gVar.d;
            Iterator it = hashMap2.entrySet().iterator();
            while (it.hasNext()) {
                pm.A2((Bitmap) ((Map.Entry) it.next()).getValue());
            }
            hashMap2.clear();
            hdd hddVar = t6gVar.c;
            if (hddVar == null || (nicVar = hddVar.cached_page) == null || (arrayList = nicVar.photos) == null) {
                return;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Photo photo = arrayList.get(i);
                i++;
                TLRPC.Photo photo2 = photo;
                if (photo2 instanceof s6g) {
                    s6g s6gVar = (s6g) photo2;
                    HashMap hashMap3 = f;
                    if (hashMap3 != null) {
                        hashMap3.remove(s6gVar.b);
                    }
                }
            }
        }
    }

    public static qrc p(qrc qrcVar) {
        psc pscVar;
        String str;
        if (qrcVar == null) {
            return qrcVar;
        }
        qrc qrcVar2 = qrcVar.text;
        if (qrcVar2 != null) {
            p(qrcVar2);
            return qrcVar;
        }
        int size = qrcVar.texts.size();
        ArrayList<qrc> arrayList = qrcVar.texts;
        if (size == 1) {
            p(arrayList.get(0));
            return qrcVar;
        }
        if (!arrayList.isEmpty()) {
            r(qrcVar.texts.get(0));
            q((qrc) b50.g(1, qrcVar.texts));
            return qrcVar;
        }
        if ((qrcVar instanceof psc) && (str = (pscVar = (psc) qrcVar).text_plain) != null) {
            pscVar.text_plain = str.trim();
        }
        return qrcVar;
    }

    public static void q(qrc qrcVar) {
        psc pscVar;
        String str;
        if (qrcVar != null) {
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                q(qrcVar2);
                return;
            }
            if (!qrcVar.texts.isEmpty()) {
                q((qrc) b50.g(1, qrcVar.texts));
            } else {
                if (!(qrcVar instanceof psc) || (str = (pscVar = (psc) qrcVar).text_plain) == null) {
                    return;
                }
                pscVar.text_plain = str.replaceAll("\\s+$", "");
            }
        }
    }

    public static void r(qrc qrcVar) {
        psc pscVar;
        String str;
        if (qrcVar != null) {
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                r(qrcVar2);
                return;
            }
            if (!qrcVar.texts.isEmpty()) {
                r(qrcVar.texts.get(0));
            } else {
                if (!(qrcVar instanceof psc) || (str = (pscVar = (psc) qrcVar).text_plain) == null) {
                    return;
                }
                pscVar.text_plain = str.replaceAll("^\\s+", "");
            }
        }
    }

    public final bkc h(JSONObject jSONObject, flc flcVar) {
        bkc bkcVar = new bkc();
        bkcVar.caption = new rkc();
        String optString = jSONObject.optString("alt");
        if (optString != null) {
            bkcVar.caption.text = p(m(optString));
            bkcVar.caption.credit = p(m(""));
        }
        String optString2 = jSONObject.optString("src");
        if (optString2 == null) {
            return null;
        }
        s6g s6gVar = new s6g();
        s6gVar.a = this;
        s6gVar.id = (-1) - flcVar.photos.size();
        s6gVar.b = optString2;
        s6gVar.c.add(optString2);
        try {
            s6gVar.d = Integer.parseInt(jSONObject.optString("width"));
        } catch (Exception unused) {
        }
        try {
            s6gVar.e = Integer.parseInt(jSONObject.optString("height"));
        } catch (Exception unused2) {
        }
        int i = s6gVar.d;
        if (i == 0) {
            i = s6gVar.e;
            s6gVar.d = i;
        }
        if (s6gVar.e == 0) {
            s6gVar.e = i;
        }
        bkcVar.photo_id = s6gVar.id;
        bkcVar.url = optString2;
        flcVar.photos.add(s6gVar);
        return bkcVar;
    }

    public final hdd i(String str, JSONObject jSONObject) {
        hdd hddVar = new hdd();
        hddVar.id = 0L;
        hddVar.url = str;
        hddVar.display_url = str;
        String string = jSONObject.getString("siteName");
        if (string != null && !"null".equals(string)) {
            hddVar.site_name = string;
        }
        String optString = jSONObject.optString("title");
        if (optString != null && !"null".equals(optString)) {
            hddVar.title = optString;
        }
        String optString2 = jSONObject.optString("byline");
        if (optString2 != null && !"null".equals(optString2) && !"by".equalsIgnoreCase(optString2)) {
            hddVar.author = optString2;
        }
        String optString3 = jSONObject.optString("excerpt");
        if (optString3 != null && !"null".equals(optString3)) {
            hddVar.description = optString3;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("content");
        if (optJSONArray != null && !"null".equals(optJSONArray)) {
            String optString4 = jSONObject.optString("title");
            if ("null".equals(optString4)) {
                optString4 = null;
            }
            "null".equals(jSONObject.optString("publishedTime"));
            JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
            flc flcVar = new flc();
            flcVar.web = true;
            flcVar.url = str;
            flcVar.blocks.addAll(j(optJSONArray2, flcVar));
            if (flcVar.blocks.isEmpty() || !(flcVar.blocks.get(0) instanceof njc)) {
                mkc mkcVar = new mkc();
                mkcVar.text = p(m(optString4));
                flcVar.blocks.add(0, mkcVar);
            }
            hddVar.cached_page = flcVar;
        }
        return hddVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [t6g] */
    /* JADX WARN: Type inference failed for: r8v5, types: [vjc] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [yjc] */
    public final ArrayList j(JSONArray jSONArray, flc flcVar) {
        s6g s6gVar;
        bkc bkcVar;
        ?? vjcVar;
        ejc ejcVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                akc akcVar = new akc();
                akcVar.text = m((String) obj);
                arrayList.add(akcVar);
            } else if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                JSONArray optJSONArray = jSONObject.optJSONArray("content");
                optString.getClass();
                char c = 65535;
                switch (optString.hashCode()) {
                    case -1274639644:
                        if (optString.equals("figure")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -577741570:
                        if (optString.equals("picture")) {
                            c = 2;
                            break;
                        }
                        break;
                    case jq7.h1 /* 97 */:
                        if (optString.equals("a")) {
                            c = 3;
                            break;
                        }
                        break;
                    case jq7.i1 /* 98 */:
                        if (optString.equals("b")) {
                            c = 4;
                            break;
                        }
                        break;
                    case jq7.p1 /* 105 */:
                        if (optString.equals("i")) {
                            c = 5;
                            break;
                        }
                        break;
                    case jq7.w1 /* 112 */:
                        if (optString.equals("p")) {
                            c = 6;
                            break;
                        }
                        break;
                    case jq7.z1 /* 115 */:
                        if (optString.equals("s")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 3273:
                        if (optString.equals("h1")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 3274:
                        if (optString.equals("h2")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 3275:
                        if (optString.equals("h3")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 3276:
                        if (optString.equals("h4")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 3277:
                        if (optString.equals("h5")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 3278:
                        if (optString.equals("h6")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 3338:
                        if (optString.equals("hr")) {
                            c = 14;
                            break;
                        }
                        break;
                    case 3549:
                        if (optString.equals("ol")) {
                            c = 15;
                            break;
                        }
                        break;
                    case 3735:
                        if (optString.equals("ul")) {
                            c = 16;
                            break;
                        }
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 17;
                            break;
                        }
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = 18;
                            break;
                        }
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = 19;
                            break;
                        }
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = 20;
                            break;
                        }
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 21;
                            break;
                        }
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = 22;
                            break;
                        }
                        break;
                    case 3536714:
                        if (optString.equals("span")) {
                            c = 23;
                            break;
                        }
                        break;
                    case 110115790:
                        if (optString.equals("table")) {
                            c = 24;
                            break;
                        }
                        break;
                    case 1303202319:
                        if (optString.equals("blockquote")) {
                            c = 25;
                            break;
                        }
                        break;
                    case 1557721666:
                        if (optString.equals("details")) {
                            c = 26;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 2:
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
                        ArrayList arrayList2 = new ArrayList();
                        bkc bkcVar2 = null;
                        qrc qrcVar = null;
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            Object obj2 = optJSONArray2.get(i2);
                            if (obj2 instanceof JSONObject) {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                String optString2 = jSONObject2.optString("tag");
                                if ("figurecaption".equalsIgnoreCase(optString2) || "caption".equalsIgnoreCase(optString2)) {
                                    qrcVar = p(l(jSONObject2, flcVar));
                                } else if ("img".equalsIgnoreCase(optString2)) {
                                    bkcVar2 = h(jSONObject2, flcVar);
                                } else if ("source".equalsIgnoreCase(optString2)) {
                                    String optString3 = jSONObject2.optString("src");
                                    if (TextUtils.isEmpty(optString3)) {
                                        String optString4 = jSONObject2.optString("srcset");
                                        if (!TextUtils.isEmpty(optString4)) {
                                            for (String str : optString4.split(",")) {
                                                arrayList2.add(str.trim().split(" ")[0].trim());
                                            }
                                        }
                                    } else {
                                        arrayList2.add(optString3);
                                    }
                                }
                            }
                        }
                        if (bkcVar2 == null) {
                            bkcVar = null;
                        } else {
                            if (qrcVar != null) {
                                rkc rkcVar = new rkc();
                                bkcVar2.caption = rkcVar;
                                rkcVar.text = qrcVar;
                                rkcVar.credit = new fsc();
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 >= flcVar.photos.size()) {
                                    s6gVar = null;
                                } else if ((flcVar.photos.get(i3) instanceof s6g) && flcVar.photos.get(i3).id == bkcVar2.photo_id) {
                                    s6gVar = (s6g) flcVar.photos.get(i3);
                                } else {
                                    i3++;
                                }
                            }
                            if (s6gVar != null) {
                                s6gVar.c.addAll(arrayList2);
                            }
                            bkcVar = bkcVar2;
                        }
                        if (bkcVar != null) {
                            arrayList.add(bkcVar);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject);
                        akc akcVar2 = new akc();
                        akcVar2.text = k(jSONArray2, flcVar);
                        arrayList.add(akcVar2);
                        break;
                    case 6:
                        akc akcVar3 = new akc();
                        akcVar3.text = p(l(jSONObject, flcVar));
                        arrayList.add(akcVar3);
                        break;
                    case '\b':
                        ojc ojcVar = new ojc();
                        ojcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(ojcVar);
                        break;
                    case '\t':
                        pjc pjcVar = new pjc();
                        pjcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(pjcVar);
                        break;
                    case '\n':
                        qjc qjcVar = new qjc();
                        qjcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(qjcVar);
                        break;
                    case 11:
                        rjc rjcVar = new rjc();
                        rjcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(rjcVar);
                        break;
                    case '\f':
                        sjc sjcVar = new sjc();
                        sjcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(sjcVar);
                        break;
                    case '\r':
                        tjc tjcVar = new tjc();
                        tjcVar.text = p(l(jSONObject, flcVar));
                        arrayList.add(tjcVar);
                        break;
                    case 14:
                        arrayList.add(new fjc());
                        break;
                    case 15:
                    case 16:
                        if ("ol".equals(jSONObject.optString("tag"))) {
                            vjcVar = new yjc();
                            JSONArray jSONArray3 = jSONObject.getJSONArray("content");
                            for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                                Object obj3 = jSONArray3.get(i4);
                                if (obj3 instanceof JSONObject) {
                                    JSONObject jSONObject3 = (JSONObject) obj3;
                                    if ("li".equals(jSONObject3.optString("tag"))) {
                                        JSONArray optJSONArray3 = jSONObject3.optJSONArray("content");
                                        if (f(optJSONArray3)) {
                                            alc alcVar = new alc();
                                            alcVar.text = k(optJSONArray3, flcVar);
                                            vjcVar.items.add(alcVar);
                                        } else {
                                            ykc ykcVar = new ykc();
                                            ykcVar.blocks.addAll(j(optJSONArray3, flcVar));
                                            vjcVar.items.add(ykcVar);
                                        }
                                    }
                                }
                            }
                        } else {
                            vjcVar = new vjc();
                            JSONArray jSONArray4 = jSONObject.getJSONArray("content");
                            for (int i5 = 0; i5 < jSONArray4.length(); i5++) {
                                Object obj4 = jSONArray4.get(i5);
                                if (obj4 instanceof JSONObject) {
                                    JSONObject jSONObject4 = (JSONObject) obj4;
                                    if ("li".equals(jSONObject4.optString("tag"))) {
                                        JSONArray optJSONArray4 = jSONObject4.optJSONArray("content");
                                        if (f(optJSONArray4)) {
                                            vkc vkcVar = new vkc();
                                            vkcVar.text = k(optJSONArray4, flcVar);
                                            vjcVar.items.add(vkcVar);
                                        } else {
                                            tkc tkcVar = new tkc();
                                            tkcVar.blocks.addAll(j(optJSONArray4, flcVar));
                                            vjcVar.items.add(tkcVar);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList.add(vjcVar);
                        break;
                    case 17:
                        bkc h = h(jSONObject, flcVar);
                        if (h != null) {
                            arrayList.add(h);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        dkc dkcVar = new dkc();
                        gsc gscVar = new gsc();
                        gscVar.text = p(l(jSONObject, flcVar));
                        dkcVar.text = gscVar;
                        dkcVar.language = "";
                        arrayList.add(dkcVar);
                        break;
                    case 24:
                        kkc kkcVar = new kkc();
                        kkcVar.bordered = true;
                        kkcVar.striped = true;
                        String optString5 = jSONObject.optString("title");
                        kkcVar.title = p(c(m(optString5 != null ? optString5 : ""), jSONObject));
                        kkcVar.rows.addAll(n(jSONObject.getJSONArray("content"), flcVar));
                        arrayList.add(kkcVar);
                        break;
                    case 25:
                        vic vicVar = new vic();
                        vicVar.text = p(l(jSONObject, flcVar));
                        jsc jscVar = new jsc();
                        jscVar.text = vicVar.text;
                        vicVar.text = jscVar;
                        arrayList.add(vicVar);
                        break;
                    case 26:
                        ejc ejcVar2 = new ejc();
                        JSONArray optJSONArray5 = jSONObject.optJSONArray("content");
                        if (optJSONArray5 == null) {
                            ejcVar = null;
                        } else {
                            int i6 = 0;
                            while (true) {
                                if (i6 < optJSONArray5.length()) {
                                    Object obj5 = optJSONArray5.get(i6);
                                    if (obj5 instanceof JSONObject) {
                                        JSONObject jSONObject5 = (JSONObject) obj5;
                                        if ("summary".equals(jSONObject5.optString("tag"))) {
                                            ejcVar2.title = p(l(jSONObject5, flcVar));
                                            optJSONArray5.remove(i6);
                                        }
                                    }
                                    i6++;
                                }
                            }
                            ejcVar2.blocks.addAll(j(optJSONArray5, flcVar));
                            ejcVar2.open = jSONObject.has("open");
                            ejcVar = ejcVar2;
                        }
                        if (ejcVar != null) {
                            arrayList.add(ejcVar);
                            break;
                        } else {
                            break;
                        }
                    default:
                        if (optJSONArray != null) {
                            arrayList.addAll(j(optJSONArray, flcVar));
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final qrc k(JSONArray jSONArray, flc flcVar) {
        char c;
        ArrayList<qrc> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                arrayList.add(m((String) obj));
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                optString.getClass();
                switch (optString.hashCode()) {
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case jq7.h1 /* 97 */:
                        if (optString.equals("a")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case jq7.i1 /* 98 */:
                        if (optString.equals("b")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case jq7.p1 /* 105 */:
                        if (optString.equals("i")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case jq7.w1 /* 112 */:
                        if (optString.equals("p")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case jq7.z1 /* 115 */:
                        if (optString.equals("s")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3152:
                        if (optString.equals("br")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                qrc qrcVar = null;
                qrcVar = null;
                qrcVar = null;
                switch (c) {
                    case 0:
                    case 2:
                        wrc wrcVar = new wrc();
                        wrcVar.text = l(jSONObject, flcVar);
                        qrcVar = wrcVar;
                        break;
                    case 1:
                        String optString2 = jSONObject.optString("href");
                        if (optString2 == null) {
                            qrcVar = l(jSONObject, flcVar);
                            break;
                        } else if (optString2.startsWith("tel:")) {
                            osc oscVar = new osc();
                            oscVar.phone = optString2.substring(4);
                            oscVar.text = l(jSONObject, flcVar);
                            qrcVar = oscVar;
                            break;
                        } else if (optString2.startsWith("mailto:")) {
                            esc escVar = new esc();
                            escVar.email = optString2.substring(7);
                            escVar.text = l(jSONObject, flcVar);
                            qrcVar = escVar;
                            break;
                        } else {
                            wsc wscVar = new wsc();
                            wscVar.url = optString2;
                            wscVar.text = l(jSONObject, flcVar);
                            qrcVar = wscVar;
                            break;
                        }
                    case 3:
                        jsc jscVar = new jsc();
                        jscVar.text = l(jSONObject, flcVar);
                        qrcVar = jscVar;
                        break;
                    case 4:
                        if (!arrayList.isEmpty()) {
                            b((qrc) b50.g(1, arrayList));
                        }
                        qrcVar = l(jSONObject, flcVar);
                        break;
                    case 5:
                        rsc rscVar = new rsc();
                        rscVar.text = l(jSONObject, flcVar);
                        qrcVar = rscVar;
                        break;
                    case 6:
                        if (!arrayList.isEmpty()) {
                            b((qrc) b50.g(1, arrayList));
                            break;
                        }
                        break;
                    case 7:
                        if (!arrayList.isEmpty()) {
                            a((qrc) b50.g(1, arrayList));
                        }
                        isc iscVar = new isc();
                        String optString3 = jSONObject.optString("src");
                        if (optString3 != null) {
                            s6g s6gVar = new s6g();
                            s6gVar.a = this;
                            s6gVar.id = (-1) - flcVar.photos.size();
                            s6gVar.b = optString3;
                            s6gVar.c.add(optString3);
                            try {
                                s6gVar.d = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused) {
                            }
                            try {
                                s6gVar.e = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused2) {
                            }
                            flcVar.photos.add(s6gVar);
                            int i2 = s6gVar.d;
                            if (i2 == 0) {
                                i2 = s6gVar.e;
                                s6gVar.d = i2;
                            }
                            if (s6gVar.e == 0) {
                                s6gVar.e = i2;
                            }
                            try {
                                iscVar.w = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused3) {
                            }
                            try {
                                iscVar.h = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused4) {
                            }
                            int i3 = iscVar.w;
                            if (i3 == 0) {
                                i3 = iscVar.h;
                                iscVar.w = i3;
                            }
                            if (iscVar.h == 0) {
                                iscVar.h = i3;
                            }
                            iscVar.photo_id = s6gVar.id;
                            qrcVar = iscVar;
                            break;
                        }
                        break;
                    case '\b':
                    case 11:
                        gsc gscVar = new gsc();
                        gscVar.text = l(jSONObject, flcVar);
                        qrcVar = gscVar;
                        break;
                    case '\t':
                        ssc sscVar = new ssc();
                        sscVar.text = l(jSONObject, flcVar);
                        qrcVar = sscVar;
                        break;
                    case '\n':
                        tsc tscVar = new tsc();
                        tscVar.text = l(jSONObject, flcVar);
                        qrcVar = tscVar;
                        break;
                    case '\f':
                        ksc kscVar = new ksc();
                        kscVar.text = l(jSONObject, flcVar);
                        qrcVar = kscVar;
                        break;
                    default:
                        qrcVar = l(jSONObject, flcVar);
                        break;
                }
                if (qrcVar != null) {
                    arrayList.add(c(qrcVar, jSONObject));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return new fsc();
        }
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        asc ascVar = new asc();
        ascVar.texts = arrayList;
        return ascVar;
    }

    public final qrc l(JSONObject jSONObject, flc flcVar) {
        qrc c = c(k(jSONObject.getJSONArray("content"), flcVar), jSONObject);
        if (jSONObject.has("bold")) {
            wrc wrcVar = new wrc();
            wrcVar.text = c;
            c = wrcVar;
        }
        if (!jSONObject.has("italic")) {
            return c;
        }
        jsc jscVar = new jsc();
        jscVar.text = c;
        return jscVar;
    }

    public final ArrayList n(JSONArray jSONArray, flc flcVar) {
        JSONObject jSONObject;
        String optString;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                if ("tr".equals(jSONObject2.optString("tag"))) {
                    elc elcVar = new elc();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        Object obj2 = jSONArray2.get(i2);
                        if ((obj2 instanceof JSONObject) && (optString = (jSONObject = (JSONObject) obj2).optString("tag")) != null && ("td".equals(optString) || "th".equals(optString))) {
                            dlc dlcVar = new dlc();
                            dlcVar.header = "th".equals(optString);
                            try {
                                dlcVar.colspan = Integer.parseInt(jSONObject.optString("colspan"));
                                dlcVar.flags |= 2;
                            } catch (Exception unused) {
                            }
                            try {
                                dlcVar.rowspan = Integer.parseInt(jSONObject.optString("rowspan"));
                                dlcVar.flags |= 4;
                            } catch (Exception unused2) {
                            }
                            dlcVar.text = p(k(jSONObject.getJSONArray("content"), flcVar));
                            if (jSONObject.has("bold") || dlcVar.header) {
                                wrc wrcVar = new wrc();
                                wrcVar.text = dlcVar.text;
                                dlcVar.text = wrcVar;
                            }
                            if (jSONObject.has("italic")) {
                                jsc jscVar = new jsc();
                                jscVar.text = dlcVar.text;
                                dlcVar.text = jscVar;
                            }
                            dlcVar.align_center = jSONObject.has("xcenter");
                            elcVar.cells.add(dlcVar);
                        }
                    }
                    arrayList.add(elcVar);
                } else {
                    JSONArray optJSONArray = jSONObject2.optJSONArray("content");
                    if (optJSONArray != null) {
                        arrayList.addAll(n(optJSONArray, flcVar));
                    }
                }
            }
        }
        return arrayList;
    }
}
