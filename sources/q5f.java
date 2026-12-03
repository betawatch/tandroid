// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class q5f {
    public static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    public static bt b(File file, Context context) {
        dqa c;
        bt btVar = new bt(0);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                if (file.exists()) {
                    XmlPullParser newPullParser = Xml.newPullParser();
                    newPullParser.setInput(fileInputStream, "UTF_8");
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            break;
                        }
                        if (next == 2 && newPullParser.getName().equals("target") && (c = c(newPullParser, context)) != null) {
                            btVar.put(c.c.b, c);
                        }
                    }
                }
                fileInputStream.close();
                return btVar;
            } finally {
            }
        } catch (Exception e) {
            file.delete();
            Log.e("ShortcutInfoCompatSaver", "Failed to load saved values from file " + file.getAbsolutePath() + ". Old state removed, new added", e);
            return btVar;
        }
    }

    public static dqa c(XmlPullParser xmlPullParser, Context context) {
        dqa dqaVar;
        Intent intent;
        if (!xmlPullParser.getName().equals("target")) {
            return null;
        }
        String a = a(xmlPullParser, "id");
        String a2 = a(xmlPullParser, "short_label");
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(a2)) {
            return null;
        }
        int parseInt = Integer.parseInt(a(xmlPullParser, "rank"));
        String a3 = a(xmlPullParser, "long_label");
        String a4 = a(xmlPullParser, "disabled_message");
        String a5 = a(xmlPullParser, "component");
        ComponentName unflattenFromString = TextUtils.isEmpty(a5) ? null : ComponentName.unflattenFromString(a5);
        String a6 = a(xmlPullParser, "icon_resource_name");
        String a7 = a(xmlPullParser, "icon_bitmap_path");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                dqaVar = null;
                break;
            }
            if (next != 2) {
                dqaVar = null;
                if (next == 3 && xmlPullParser.getName().equals("target")) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("intent")) {
                    String a8 = a(xmlPullParser, "action");
                    String a9 = a(xmlPullParser, "targetPackage");
                    String a10 = a(xmlPullParser, "targetClass");
                    if (a8 == null) {
                        intent = null;
                    } else {
                        intent = new Intent(a8);
                        if (!TextUtils.isEmpty(a9) && !TextUtils.isEmpty(a10)) {
                            intent.setClassName(a9, a10);
                        }
                    }
                    if (intent != null) {
                        arrayList.add(intent);
                    }
                } else if (name.equals("categories")) {
                    String a11 = a(xmlPullParser, "name");
                    if (!TextUtils.isEmpty(a11)) {
                        hashSet.add(a11);
                    }
                }
            }
        }
        wpa wpaVar = new wpa();
        wpaVar.a = context;
        wpaVar.b = a;
        wpaVar.e = a2;
        wpaVar.m = parseInt;
        if (!TextUtils.isEmpty(a3)) {
            wpaVar.f = a3;
        }
        if (!TextUtils.isEmpty(a4)) {
            wpaVar.g = a4;
        }
        if (unflattenFromString != null) {
            wpaVar.d = unflattenFromString;
        }
        if (!arrayList.isEmpty()) {
            wpaVar.c = (Intent[]) arrayList.toArray(new Intent[0]);
        }
        if (!hashSet.isEmpty()) {
            dt dtVar = new dt(0);
            dtVar.addAll(hashSet);
            wpaVar.j = dtVar;
        }
        if (TextUtils.isEmpty(wpaVar.e)) {
            nf6.i("Shortcut must have a non-empty label");
            return dqaVar;
        }
        Intent[] intentArr = wpaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return new dqa(wpaVar, a6, a7);
        }
        nf6.i("Shortcut must have an intent");
        return dqaVar;
    }

    public static void d(XmlSerializer xmlSerializer, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xmlSerializer.attribute(null, str, str2);
    }

    public static void e(XmlSerializer xmlSerializer, dqa dqaVar) {
        xmlSerializer.startTag(null, "target");
        wpa wpaVar = dqaVar.c;
        String str = dqaVar.b;
        String str2 = dqaVar.a;
        d(xmlSerializer, "id", wpaVar.b);
        d(xmlSerializer, "short_label", wpaVar.e.toString());
        d(xmlSerializer, "rank", Integer.toString(wpaVar.m));
        if (!TextUtils.isEmpty(wpaVar.f)) {
            d(xmlSerializer, "long_label", wpaVar.f.toString());
        }
        if (!TextUtils.isEmpty(wpaVar.g)) {
            d(xmlSerializer, "disabled_message", wpaVar.g.toString());
        }
        ComponentName componentName = wpaVar.d;
        if (componentName != null) {
            d(xmlSerializer, "component", componentName.flattenToString());
        }
        if (!TextUtils.isEmpty(str2)) {
            d(xmlSerializer, "icon_resource_name", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            d(xmlSerializer, "icon_bitmap_path", str);
        }
        Intent[] intentArr = wpaVar.c;
        for (Intent intent : (Intent[]) Arrays.copyOf(intentArr, intentArr.length)) {
            xmlSerializer.startTag(null, "intent");
            d(xmlSerializer, "action", intent.getAction());
            if (intent.getComponent() != null) {
                d(xmlSerializer, "targetPackage", intent.getComponent().getPackageName());
                d(xmlSerializer, "targetClass", intent.getComponent().getClassName());
            }
            xmlSerializer.endTag(null, "intent");
        }
        for (String str3 : wpaVar.j) {
            if (!TextUtils.isEmpty(str3)) {
                xmlSerializer.startTag(null, "categories");
                d(xmlSerializer, "name", str3);
                xmlSerializer.endTag(null, "categories");
            }
        }
        xmlSerializer.endTag(null, "target");
    }
}
