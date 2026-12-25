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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class gmf {
    public static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    public static ru b(File file, Context context) {
        h2b c;
        ru ruVar = new ru(0);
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
                            ruVar.put(c.c.b, c);
                        }
                    }
                }
                fileInputStream.close();
                return ruVar;
            } finally {
            }
        } catch (Exception e) {
            file.delete();
            Log.e("ShortcutInfoCompatSaver", "Failed to load saved values from file " + file.getAbsolutePath() + ". Old state removed, new added", e);
            return ruVar;
        }
    }

    public static h2b c(XmlPullParser xmlPullParser, Context context) {
        h2b h2bVar;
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
                h2bVar = null;
                break;
            }
            if (next != 2) {
                h2bVar = null;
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
        b2b b2bVar = new b2b();
        b2bVar.a = context;
        b2bVar.b = a;
        b2bVar.e = a2;
        b2bVar.m = parseInt;
        if (!TextUtils.isEmpty(a3)) {
            b2bVar.f = a3;
        }
        if (!TextUtils.isEmpty(a4)) {
            b2bVar.g = a4;
        }
        if (unflattenFromString != null) {
            b2bVar.d = unflattenFromString;
        }
        if (!arrayList.isEmpty()) {
            b2bVar.c = (Intent[]) arrayList.toArray(new Intent[0]);
        }
        if (!hashSet.isEmpty()) {
            tu tuVar = new tu(0);
            tuVar.addAll(hashSet);
            b2bVar.j = tuVar;
        }
        if (TextUtils.isEmpty(b2bVar.e)) {
            to6.k("Shortcut must have a non-empty label");
            return h2bVar;
        }
        Intent[] intentArr = b2bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return new h2b(b2bVar, a6, a7);
        }
        to6.k("Shortcut must have an intent");
        return h2bVar;
    }

    public static void d(XmlSerializer xmlSerializer, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xmlSerializer.attribute(null, str, str2);
    }

    public static void e(XmlSerializer xmlSerializer, h2b h2bVar) {
        xmlSerializer.startTag(null, "target");
        b2b b2bVar = h2bVar.c;
        String str = h2bVar.b;
        String str2 = h2bVar.a;
        d(xmlSerializer, "id", b2bVar.b);
        d(xmlSerializer, "short_label", b2bVar.e.toString());
        d(xmlSerializer, "rank", Integer.toString(b2bVar.m));
        if (!TextUtils.isEmpty(b2bVar.f)) {
            d(xmlSerializer, "long_label", b2bVar.f.toString());
        }
        if (!TextUtils.isEmpty(b2bVar.g)) {
            d(xmlSerializer, "disabled_message", b2bVar.g.toString());
        }
        ComponentName componentName = b2bVar.d;
        if (componentName != null) {
            d(xmlSerializer, "component", componentName.flattenToString());
        }
        if (!TextUtils.isEmpty(str2)) {
            d(xmlSerializer, "icon_resource_name", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            d(xmlSerializer, "icon_bitmap_path", str);
        }
        Intent[] intentArr = b2bVar.c;
        for (Intent intent : (Intent[]) Arrays.copyOf(intentArr, intentArr.length)) {
            xmlSerializer.startTag(null, "intent");
            d(xmlSerializer, "action", intent.getAction());
            if (intent.getComponent() != null) {
                d(xmlSerializer, "targetPackage", intent.getComponent().getPackageName());
                d(xmlSerializer, "targetClass", intent.getComponent().getClassName());
            }
            xmlSerializer.endTag(null, "intent");
        }
        for (String str3 : b2bVar.j) {
            if (!TextUtils.isEmpty(str3)) {
                xmlSerializer.startTag(null, "categories");
                d(xmlSerializer, "name", str3);
                xmlSerializer.endTag(null, "categories");
            }
        }
        xmlSerializer.endTag(null, "target");
    }
}
