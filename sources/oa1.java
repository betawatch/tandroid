// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class oa1 implements ny5, Serializable {
    public static final Object NO_RECEIVER = na1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ny5 reflected;
    private final String signature;

    public oa1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // ny5
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ny5
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ny5 compute() {
        ny5 ny5Var = this.reflected;
        if (ny5Var != null) {
            return ny5Var;
        }
        ny5 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public ny5 computeReflected() {
        m99.a.getClass();
        return this;
    }

    @Override // my5
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public oy5 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return m99.a(cls);
        }
        m99.a.getClass();
        return new dy7(cls);
    }

    @Override // ny5
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ny5 getReflected();

    @Override // ny5
    public sy5 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ny5
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ny5
    public ty5 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ny5
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ny5
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ny5
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
