// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pei {
    public static rdf a(rdf rdfVar, String[] strArr, Map map) {
        int i = 0;
        if (rdfVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (rdf) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                rdf rdfVar2 = new rdf();
                int length = strArr.length;
                while (i < length) {
                    rdfVar2.a((rdf) map.get(strArr[i]));
                    i++;
                }
                return rdfVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                rdfVar.a((rdf) map.get(strArr[0]));
                return rdfVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    rdfVar.a((rdf) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return rdfVar;
    }
}
