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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class s4f {
    public static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    public static os b(File file, Context context) {
        npa c;
        os osVar = new os(0);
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
                            osVar.put(c.c.b, c);
                        }
                    }
                }
                fileInputStream.close();
                return osVar;
            } finally {
            }
        } catch (Exception e) {
            file.delete();
            Log.e("ShortcutInfoCompatSaver", "Failed to load saved values from file " + file.getAbsolutePath() + ". Old state removed, new added", e);
            return osVar;
        }
    }

    public static npa c(XmlPullParser xmlPullParser, Context context) {
        npa npaVar;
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
                npaVar = null;
                break;
            }
            if (next != 2) {
                npaVar = null;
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
        hpa hpaVar = new hpa();
        hpaVar.a = context;
        hpaVar.b = a;
        hpaVar.e = a2;
        hpaVar.m = parseInt;
        if (!TextUtils.isEmpty(a3)) {
            hpaVar.f = a3;
        }
        if (!TextUtils.isEmpty(a4)) {
            hpaVar.g = a4;
        }
        if (unflattenFromString != null) {
            hpaVar.d = unflattenFromString;
        }
        if (!arrayList.isEmpty()) {
            hpaVar.c = (Intent[]) arrayList.toArray(new Intent[0]);
        }
        if (!hashSet.isEmpty()) {
            qs qsVar = new qs(0);
            qsVar.addAll(hashSet);
            hpaVar.j = qsVar;
        }
        if (TextUtils.isEmpty(hpaVar.e)) {
            ue6.j("Shortcut must have a non-empty label");
            return npaVar;
        }
        Intent[] intentArr = hpaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return new npa(hpaVar, a6, a7);
        }
        ue6.j("Shortcut must have an intent");
        return npaVar;
    }

    public static void d(XmlSerializer xmlSerializer, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xmlSerializer.attribute(null, str, str2);
    }

    public static void e(XmlSerializer xmlSerializer, npa npaVar) {
        xmlSerializer.startTag(null, "target");
        hpa hpaVar = npaVar.c;
        String str = npaVar.b;
        String str2 = npaVar.a;
        d(xmlSerializer, "id", hpaVar.b);
        d(xmlSerializer, "short_label", hpaVar.e.toString());
        d(xmlSerializer, "rank", Integer.toString(hpaVar.m));
        if (!TextUtils.isEmpty(hpaVar.f)) {
            d(xmlSerializer, "long_label", hpaVar.f.toString());
        }
        if (!TextUtils.isEmpty(hpaVar.g)) {
            d(xmlSerializer, "disabled_message", hpaVar.g.toString());
        }
        ComponentName componentName = hpaVar.d;
        if (componentName != null) {
            d(xmlSerializer, "component", componentName.flattenToString());
        }
        if (!TextUtils.isEmpty(str2)) {
            d(xmlSerializer, "icon_resource_name", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            d(xmlSerializer, "icon_bitmap_path", str);
        }
        Intent[] intentArr = hpaVar.c;
        for (Intent intent : (Intent[]) Arrays.copyOf(intentArr, intentArr.length)) {
            xmlSerializer.startTag(null, "intent");
            d(xmlSerializer, "action", intent.getAction());
            if (intent.getComponent() != null) {
                d(xmlSerializer, "targetPackage", intent.getComponent().getPackageName());
                d(xmlSerializer, "targetClass", intent.getComponent().getClassName());
            }
            xmlSerializer.endTag(null, "intent");
        }
        for (String str3 : hpaVar.j) {
            if (!TextUtils.isEmpty(str3)) {
                xmlSerializer.startTag(null, "categories");
                d(xmlSerializer, "name", str3);
                xmlSerializer.endTag(null, "categories");
            }
        }
        xmlSerializer.endTag(null, "target");
    }
}
